package org.mammamia.common.util;

import org.apache.tika.Tika;
import org.mammamia.common.exception.BadRequestException;
import org.mammamia.common.exception.type.ErrorCode;

import java.io.IOException;
import java.io.InputStream;
import java.util.Set;

public class FileMimeTypeValidationUtil {

    private static final Tika tika = new Tika();

    private static final Set<String> ALLOWED_MIME_TYPES = Set.of(
        "application/pdf",
        "image/jpeg",
        "image/png",
        "image/gif",
        "image/webp",
        "image/heif",
        "image/heic",
        "video/mp4",
        "video/quicktime",
        "video/x-m4v",
        "video/webm",
        "audio/mpeg",
        "audio/wav",
        "audio/aac",
        "audio/mp4",
        "audio/x-m4a",
        "audio/flac"
    );

    public static void validate(InputStream inputStream) {
        try {
            String mimeType = tika.detect(inputStream);
            if (!ALLOWED_MIME_TYPES.contains(mimeType)) {
                throw new BadRequestException(ErrorCode.INVALID_MIME_TYPE);
            }
        } catch (IOException e) {
            throw new BadRequestException(ErrorCode.INVALID_MIME_TYPE);
        }
    }
}
