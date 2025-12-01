package org.mammamia.common.util;

import java.util.Locale;
import java.util.Set;

public class ImageTypeClassifier {
    private static final Set<String> ALLOWED_EXTENSIONS = Set.of(
        "jpg", "jpeg", "png", "gif", "bmp", "tiff", "tif", "webp", "svg",
        "ico", "heif", "heic", "raw", "cr2", "crw", "nef", "orf", "dng", "psd", "ai", "eps"
    );

    public static boolean isImage(String fileName) {
        String extension = extractExtension(fileName);
        return ALLOWED_EXTENSIONS.contains(extension.toLowerCase(Locale.ROOT));
    }

    private static String extractExtension(String fileName) {
        int dotIndex = fileName.lastIndexOf('.');
        if (dotIndex == -1 || dotIndex == fileName.length() - 1) {
            return "";
        }
        return fileName.substring(dotIndex + 1);
    }
}
