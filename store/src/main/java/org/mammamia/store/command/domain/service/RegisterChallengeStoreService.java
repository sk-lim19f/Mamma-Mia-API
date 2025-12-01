package org.mammamia.store.command.domain.service;

import lombok.RequiredArgsConstructor;
import org.mammamia.common.config.S3Property;
import org.mammamia.common.exception.BadRequestException;
import org.mammamia.common.exception.type.ErrorCode;
import org.mammamia.common.util.FilePathResolver;
import org.mammamia.common.util.UploadFileUtil;
import org.mammamia.store.command.domain.entity.*;
import org.mammamia.store.command.domain.repository.*;
import org.mammamia.store.command.domain.service.dto.RegisterChallengeStoreInput;
import org.mammamia.store.command.domain.service.dto.RegisterChallengeStoreInput.RegisterChallengeStoreInputBusinessHour;
import org.mammamia.store.command.domain.service.dto.RegisterChallengeStoreInput.RegisterChallengeStoreInputFacility;
import org.mammamia.store.command.domain.service.dto.RegisterChallengeStoreInput.RegisterChallengeStoreInputMenu;
import org.mammamia.store.command.domain.service.dto.RegisterChallengeStoreOutput;
import org.mammamia.store.command.domain.type.FacilityCode;
import org.mammamia.store.command.domain.type.StoreStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalTime;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class RegisterChallengeStoreService {

    private final ChallengeApplicationStoreRepository challengeApplicationStoreRepository;
    private final ChallengeApplicationStoreStatusHistoryRepository challengeApplicationStoreStatusHistoryRepository;
    private final FacilityRepository facilityRepository;
    private final CategoryRepository categoryRepository;
    private final StationRepository stationRepository;
    private final S3Property s3Property;
    private final UploadFileUtil uploadFileUtil;

    public RegisterChallengeStoreOutput register(
        Long memberId,
        RegisterChallengeStoreInput input,
        List<MultipartFile> storeImages,
        List<MultipartFile> menuImages
    ) {
        ChallengeApplicationStore store = registerStore(memberId, input);

        registerBusinessHour(store, input);

        registerStoreImages(store, storeImages);

        registerStoreMenus(store, input.registerChallengeStoreInputMenus(), menuImages);

        registerFacilities(store, input.facilities());

        challengeApplicationStoreStatusHistoryRepository.save(
            ChallengeApplicationStoreStatusHistory.pending(
                store,
                null
            )
        );

        return RegisterChallengeStoreOutput.from(store.getId());
    }

    private ChallengeApplicationStore registerStore(Long memberId, RegisterChallengeStoreInput input) {
        Category category = categoryRepository.findByName(input.category())
            .orElseThrow(() -> new BadRequestException(ErrorCode.CATEGORY_NOT_FOUND));

        Station station = stationRepository.findByName(("충무로"))
            .orElseThrow(() -> new BadRequestException(ErrorCode.STATION_NOT_FOUND));

        return challengeApplicationStoreRepository.save(
            new ChallengeApplicationStore(
                memberId,
                input.name(),
                input.comment(),
                input.address(),
                input.latitude(),
                input.longitude(),
                category,
                station,
                0,
                StoreStatus.CHALLENGE.getStatus()
            )
        );
    }

    private void registerBusinessHour(ChallengeApplicationStore store, RegisterChallengeStoreInput input) {
        for (RegisterChallengeStoreInputBusinessHour registerChallengeStoreInputBusinessHour : input.registerChallengeStoreInputBusinessHours()) {
            store.addHour(
                registerChallengeStoreInputBusinessHour.dayOfWeek(),
                parseOrNull(registerChallengeStoreInputBusinessHour.openTime()),
                parseOrNull(registerChallengeStoreInputBusinessHour.closeTime()),
                parseOrNull(registerChallengeStoreInputBusinessHour.breakStart()),
                parseOrNull(registerChallengeStoreInputBusinessHour.breakEnd()),
                parseOrNull(registerChallengeStoreInputBusinessHour.lastOrder())
            );
        }
    }

    private void registerStoreImages(ChallengeApplicationStore store, List<MultipartFile> storeImages) {
        for (MultipartFile storeImage : storeImages) {
            String fileName = Objects.requireNonNull(storeImage).getOriginalFilename();
            String uploadFileName = resolveStoreImageFilePath() + "/" + UUID.randomUUID() + "." + fileName;
            String imageUrl = s3Property.cloudFrontBaseUrl() + "/" + uploadFileName;

            store.addImage(imageUrl);

            uploadFileUtil.upload(
                s3Property.storeImageBucket(),
                uploadFileName,
                storeImage
            );
        }
    }

    private void registerStoreMenus(ChallengeApplicationStore store, List<RegisterChallengeStoreInputMenu> input, List<MultipartFile> menuImages) {
        for (int i = 0; i < input.size(); i++) {
            MultipartFile file = menuImages.get(i);
            RegisterChallengeStoreInputMenu registerChallengeStoreInputMenu = input.get(i);

            String fileName = Objects.requireNonNull(file.getOriginalFilename());
            String uploadFileName = resolveMenuImageFilePath() + "/" + UUID.randomUUID() + "." + fileName;
            String imageUrl = s3Property.cloudFrontBaseUrl() + "/" + uploadFileName;

            uploadFileUtil.upload(
                s3Property.menuImageBucket(),
                uploadFileName,
                file
            );

            store.addMenu(
                registerChallengeStoreInputMenu.name(),
                registerChallengeStoreInputMenu.price(),
                imageUrl
            );
        }
    }

    private void registerFacilities(ChallengeApplicationStore store, RegisterChallengeStoreInputFacility input) {
        Set<FacilityCode> facilityCodes = FacilityCode.fromFlags(
            input.parking(),
            input.takeout(),
            input.delivery(),
            input.indoorRestroom(),
            input.outdoorRestroom(),
            input.groupSeating()
        );

        Set<String> codes = facilityCodes.stream()
            .map(FacilityCode::getCode)
            .collect(Collectors.toSet());

        List<Facility> facility = facilityRepository.findByCodeIn(codes);

        if (facility.size() != facilityCodes.size()) {
            throw new BadRequestException(ErrorCode.INVALID_FACILITY_CODE);
        }

        facility.forEach(store::addFacility);
    }

    private LocalTime parseOrNull(String hhmm) {
        return (hhmm == null || hhmm.isBlank()) ? null : LocalTime.parse(hhmm);
    }

    private String resolveStoreImageFilePath() {
        return "store-image/" + FilePathResolver.resolve();
    }

    private String resolveMenuImageFilePath() {
        return "menu-image/" + FilePathResolver.resolve();
    }
}
