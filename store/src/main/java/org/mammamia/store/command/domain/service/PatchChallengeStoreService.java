package org.mammamia.store.command.domain.service;

import lombok.RequiredArgsConstructor;
import org.mammamia.common.config.S3Property;
import org.mammamia.common.exception.BadRequestException;
import org.mammamia.common.exception.type.ErrorCode;
import org.mammamia.common.util.FilePathResolver;
import org.mammamia.common.util.UploadFileUtil;
import org.mammamia.store.command.domain.entity.ChallengeApplicationStore;
import org.mammamia.store.command.domain.entity.Facility;
import org.mammamia.store.command.domain.repository.ChallengeApplicationStoreRepository;
import org.mammamia.store.command.domain.repository.FacilityRepository;
import org.mammamia.store.command.domain.service.dto.PatchChallengeStoreInput;
import org.mammamia.store.command.domain.service.dto.PatchChallengeStoreInput.PatchChallengeStoreInputMenu;
import org.mammamia.store.command.domain.type.FacilityCode;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class PatchChallengeStoreService {

    private final ChallengeApplicationStoreRepository challengeApplicationStoreRepository;
    private final FacilityRepository facilityRepository;
    private final S3Property s3Property;
    private final UploadFileUtil uploadFileUtil;

    public void patch(
        Long memberId,
        PatchChallengeStoreInput input,
        List<MultipartFile> storeImages,
        List<MultipartFile> menuImages
    ) {
        ChallengeApplicationStore store = challengeApplicationStoreRepository.findById(input.storeId())
            .orElseThrow(() -> new BadRequestException(ErrorCode.STORE_NOT_FOUND));

        if (!store.isOwner(memberId)) {
            throw new BadRequestException(ErrorCode.ACCESS_DENIED);
        }

        patchComment(store, input);
        patchBusinessHours(store, input);
        patchStoreImages(store, storeImages);
        patchMenus(store, input, menuImages);
        patchFacilities(store, input);
    }

    private void patchComment(ChallengeApplicationStore store, PatchChallengeStoreInput input) {
        if (input.comment() != null) {
            store.updateComment(input.comment());
        }
    }

    private void patchBusinessHours(ChallengeApplicationStore store, PatchChallengeStoreInput input) {
        Optional.ofNullable(input.patchChallengeStoreInputBusinessHours())
            .filter(hours -> !hours.isEmpty())
            .ifPresent(hours -> {
                store.clearHours();
                hours.forEach(hour -> store.addHour(
                    hour.dayOfWeek(),
                    parseOrNull(hour.openTime()),
                    parseOrNull(hour.closeTime()),
                    parseOrNull(hour.breakStart()),
                    parseOrNull(hour.breakEnd()),
                    parseOrNull(hour.lastOrder())
                ));
            });
    }

    private void patchStoreImages(ChallengeApplicationStore store, List<MultipartFile> storeImages) {
        Optional.ofNullable(storeImages)
            .filter(images -> !images.isEmpty())
            .ifPresent(images -> {
                store.clearImages();

                images.forEach(image -> {
                    String uploadFileName =
                        FilePathResolver.resolve("store-image") + "/" + UUID.randomUUID() + "_" + image.getOriginalFilename();

                    String imageUrl = s3Property.cloudFrontBaseUrl() + "/" + uploadFileName;

                    store.addImage(imageUrl);
                    uploadFileUtil.upload(s3Property.storeImageBucket(), uploadFileName, image);
                });
            });
    }

    private void patchMenus(
        ChallengeApplicationStore store,
        PatchChallengeStoreInput input,
        List<MultipartFile> menuImages
    ) {
        List<PatchChallengeStoreInputMenu> menus = input.patchChallengeStoreInputMenus();
        if (menus == null || menus.isEmpty()) {
            return;
        }

        store.clearMenus();

        for (int i = 0; i < menus.size(); i++) {
            PatchChallengeStoreInputMenu menu = menus.get(i);
            MultipartFile menuImage = menuImages.get(i);

            String uploadFileName = FilePathResolver.resolve("menu-image")
                + "/" + UUID.randomUUID() + "_" + menuImage.getOriginalFilename();

            uploadFileUtil.upload(s3Property.menuImageBucket(), uploadFileName, menuImage);
            String imageUrl = s3Property.cloudFrontBaseUrl() + "/" + uploadFileName;

            store.addMenu(menu.name(), menu.price(), imageUrl);
        }
    }

    private void patchFacilities(ChallengeApplicationStore store, PatchChallengeStoreInput input) {
        Optional.ofNullable(input.facilities()).ifPresent(it -> {
            var facilityCodes = FacilityCode.fromFlags(
                it.parking(),
                it.takeout(),
                it.delivery(),
                it.indoorRestroom(),
                it.outdoorRestroom(),
                it.groupSeating()
            );

            store.clearFacilities();

            if (facilityCodes.isEmpty()) {
                return;
            }

            var codes = FacilityCode.toCodes(facilityCodes);
            List<Facility> facilities = facilityRepository.findByCodeIn(codes);

            facilities.forEach(store::addFacility);
        });
    }

    private LocalTime parseOrNull(String hhmm) {
        return (hhmm == null || hhmm.isBlank()) ? null : LocalTime.parse(hhmm);
    }
}
