package org.mammamia.member.command.api;

import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.SchemaProperty;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import lombok.RequiredArgsConstructor;
import org.mammamia.common.annotation.MemberId;
import org.mammamia.member.command.api.dto.PatchProfileRequest;
import org.mammamia.member.command.executor.PatchProfileExecutor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RequestMapping("/api/v1/member")
@RestController
@RequiredArgsConstructor
public class PatchProfileController {

    private final PatchProfileExecutor patchProfileExecutor;


    @PatchMapping(value = "/profile-update", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)

    @RequestBody(
        required = true,
        content = @Content(
            mediaType = MediaType.MULTIPART_FORM_DATA_VALUE,

            schema = @Schema(
                type = "object",
                requiredProperties = {"request", "profileImage"}
            ),

            schemaProperties = {
                @SchemaProperty(
                    name = "request",
                    schema = @Schema(implementation = PatchProfileRequest.class)
                ),
                @SchemaProperty(
                    name = "profileImage",
                    array = @ArraySchema(
                        schema = @Schema(type = "string", format = "binary"),
                        minItems = 1, maxItems = 1
                    )
                )
            }
        )
    )

    public ResponseEntity<Void> patch(
        @MemberId Long memberId,
        @RequestPart(value = "image", required = false) MultipartFile image,
        @RequestPart(value = "nickname", required = false) PatchProfileRequest request
    ) {
        patchProfileExecutor.execute(memberId, image, request);
        return ResponseEntity.ok().build();
    }
}
