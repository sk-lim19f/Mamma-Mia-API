package org.mammamia.store.command.api;

import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.SchemaProperty;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import lombok.RequiredArgsConstructor;
import org.mammamia.common.annotation.MemberId;
import org.mammamia.store.command.api.dto.PatchChallengeStoreRequest;
import org.mammamia.store.command.api.dto.RegisterChallengeStoreRequest;
import org.mammamia.store.command.executor.PatchChallengeStoreExecutor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RequestMapping("/api/v1/store")
@RestController
@RequiredArgsConstructor
public class PatchChallengeStoreController {

    private final PatchChallengeStoreExecutor patchChallengeStoreExecutor;

    @PatchMapping(
        value = "/challenge-application",
        consumes = MediaType.MULTIPART_FORM_DATA_VALUE
    )

    @RequestBody(
        required = true,
        content = @Content(
            mediaType = MediaType.MULTIPART_FORM_DATA_VALUE,

            schema = @Schema(
                type = "object",
                requiredProperties = {"request", "storeImages", "menuImages"}
            ),

            schemaProperties = {
                @SchemaProperty(
                    name = "request",
                    schema = @Schema(implementation = RegisterChallengeStoreRequest.class)
                ),
                @SchemaProperty(
                    name = "storeImages",
                    array = @ArraySchema(
                        schema = @Schema(type = "string", format = "binary"),
                        minItems = 1, maxItems = 3
                    )
                ),
                @SchemaProperty(
                    name = "menuImages",
                    array = @ArraySchema(
                        schema = @Schema(type = "string", format = "binary"),
                        minItems = 1, maxItems = 6
                    )
                )
            }
        )
    )

    public ResponseEntity<Void> patch(
        @MemberId Long memberId,
        @RequestPart("request") PatchChallengeStoreRequest request,
        @RequestPart("storeImages") List<MultipartFile> storeImages,
        @RequestPart("menuImages") List<MultipartFile> menuImages
    ) {
        patchChallengeStoreExecutor.execute(memberId, request, storeImages, menuImages);
        return ResponseEntity.ok().build();
    }
}
