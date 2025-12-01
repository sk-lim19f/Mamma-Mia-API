package org.mammamia.store.command.api;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.SchemaProperty;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.mammamia.common.annotation.MemberId;
import org.mammamia.store.command.api.dto.RegisterChallengeStoreRequest;
import org.mammamia.store.command.api.dto.RegisterChallengeStoreResponse;
import org.mammamia.store.command.executor.RegisterChallengeStoreExecutor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Tag(name = "도전 맛집 등록")
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/store")
public class RegisterChallengeStoreController {

    private final RegisterChallengeStoreExecutor registerChallengeStoreExecutor;

    @Operation(
        summary = "도전 맛집 등록"
    )
    @PostMapping(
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
    public ResponseEntity<RegisterChallengeStoreResponse> register(
        @MemberId Long memberId,
        @RequestPart("request") RegisterChallengeStoreRequest request,
        @RequestPart("storeImages") List<MultipartFile> storeImages,
        @RequestPart("menuImages") List<MultipartFile> menuImages
    ) {
        RegisterChallengeStoreResponse response = registerChallengeStoreExecutor.execute(memberId, request, storeImages, menuImages);
        return ResponseEntity.ok(response);
    }
}
