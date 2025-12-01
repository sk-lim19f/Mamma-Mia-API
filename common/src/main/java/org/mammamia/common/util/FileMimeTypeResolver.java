package org.mammamia.common.util;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

public class FileMimeTypeResolver {

    private static final Map<String, String> extensionToMimeTypeMap = new HashMap<>();

    static {
        extensionToMimeTypeMap.put("aac", "audio/aac");
        extensionToMimeTypeMap.put("abw", "application/x-abiword");
        extensionToMimeTypeMap.put("arc", "application/x-freearc");
        extensionToMimeTypeMap.put("avif", "image/avif");
        extensionToMimeTypeMap.put("avi", "video/x-msvideo");
        extensionToMimeTypeMap.put("azw", "application/vnd.amazon.ebook");
        extensionToMimeTypeMap.put("bin", "application/octet-stream");
        extensionToMimeTypeMap.put("bmp", "image/bmp");
        extensionToMimeTypeMap.put("bz", "application/x-bzip");
        extensionToMimeTypeMap.put("bz2", "application/x-bzip2");
        extensionToMimeTypeMap.put("cda", "application/x-cdf");
        extensionToMimeTypeMap.put("csh", "application/x-csh");
        extensionToMimeTypeMap.put("css", "text/css");
        extensionToMimeTypeMap.put("csv", "text/csv");
        extensionToMimeTypeMap.put("doc", "application/msword");
        extensionToMimeTypeMap.put("docx", "application/vnd.openxmlformats-officedocument.wordprocessingml.document");
        extensionToMimeTypeMap.put("eot", "application/vnd.ms-fontobject");
        extensionToMimeTypeMap.put("epub", "application/epub+zip");
        extensionToMimeTypeMap.put("flac", "audio/flac");
        extensionToMimeTypeMap.put("gz", "application/gzip");
        extensionToMimeTypeMap.put("gif", "image/gif");
        extensionToMimeTypeMap.put("heic", "image/heic");
        extensionToMimeTypeMap.put("heif", "image/heif");
        extensionToMimeTypeMap.put("htm", "text/html");
        extensionToMimeTypeMap.put("html", "text/html");
        extensionToMimeTypeMap.put("ico", "image/vnd.microsoft.icon");
        extensionToMimeTypeMap.put("ics", "text/calendar");
        extensionToMimeTypeMap.put("jar", "application/java-archive");
        extensionToMimeTypeMap.put("jpeg", "image/jpeg");
        extensionToMimeTypeMap.put("jpg", "image/jpeg");
        extensionToMimeTypeMap.put("js", "text/javascript");
        extensionToMimeTypeMap.put("json", "application/json");
        extensionToMimeTypeMap.put("jsonld", "application/ld+json");
        extensionToMimeTypeMap.put("m4a", "audio/mp4");
        extensionToMimeTypeMap.put("m4v", "video/mp4");
        extensionToMimeTypeMap.put("mid", "audio/midi");
        extensionToMimeTypeMap.put("midi", "audio/midi");
        extensionToMimeTypeMap.put("mjs", "text/javascript");
        extensionToMimeTypeMap.put("mov", "video/quicktime");
        extensionToMimeTypeMap.put("mp3", "audio/mpeg");
        extensionToMimeTypeMap.put("mp4", "video/mp4");
        extensionToMimeTypeMap.put("mpeg", "video/mpeg");
        extensionToMimeTypeMap.put("mpkg", "application/vnd.apple.installer+xml");
        extensionToMimeTypeMap.put("odp", "application/vnd.oasis.opendocument.presentation");
        extensionToMimeTypeMap.put("ods", "application/vnd.oasis.opendocument.spreadsheet");
        extensionToMimeTypeMap.put("odt", "application/vnd.oasis.opendocument.text");
        extensionToMimeTypeMap.put("oga", "audio/ogg");
        extensionToMimeTypeMap.put("ogv", "video/ogg");
        extensionToMimeTypeMap.put("ogx", "application/ogg");
        extensionToMimeTypeMap.put("opus", "audio/opus");
        extensionToMimeTypeMap.put("otf", "font/otf");
        extensionToMimeTypeMap.put("png", "image/png");
        extensionToMimeTypeMap.put("pdf", "application/pdf");
        extensionToMimeTypeMap.put("php", "application/x-httpd-php");
        extensionToMimeTypeMap.put("ppt", "application/vnd.ms-powerpoint");
        extensionToMimeTypeMap.put("pptx", "application/vnd.openxmlformats-officedocument.presentationml.presentation");
        extensionToMimeTypeMap.put("rar", "application/vnd.rar");
        extensionToMimeTypeMap.put("rtf", "application/rtf");
        extensionToMimeTypeMap.put("sh", "application/x-sh");
        extensionToMimeTypeMap.put("svg", "image/svg+xml");
        extensionToMimeTypeMap.put("tar", "application/x-tar");
        extensionToMimeTypeMap.put("tif", "image/tiff");
        extensionToMimeTypeMap.put("tiff", "image/tiff");
        extensionToMimeTypeMap.put("ts", "video/mp2t");
        extensionToMimeTypeMap.put("ttf", "font/ttf");
        extensionToMimeTypeMap.put("txt", "text/plain");
        extensionToMimeTypeMap.put("vsd", "application/vnd.visio");
        extensionToMimeTypeMap.put("wav", "audio/wav");
        extensionToMimeTypeMap.put("weba", "audio/webm");
        extensionToMimeTypeMap.put("webm", "video/webm");
        extensionToMimeTypeMap.put("webp", "image/webp");
        extensionToMimeTypeMap.put("woff", "font/woff");
        extensionToMimeTypeMap.put("woff2", "font/woff2");
        extensionToMimeTypeMap.put("xhtml", "application/xhtml+xml");
        extensionToMimeTypeMap.put("xls", "application/vnd.ms-excel");
        extensionToMimeTypeMap.put("xlsx", "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        extensionToMimeTypeMap.put("xml", "application/xml");
        extensionToMimeTypeMap.put("xul", "application/vnd.mozilla.xul+xml");
        extensionToMimeTypeMap.put("zip", "application/zip");
        extensionToMimeTypeMap.put("3gp", "video/3gpp");
        extensionToMimeTypeMap.put("3g2", "video/3gpp2");
        extensionToMimeTypeMap.put("7z", "application/x-7z-compressed");
    }

    public static String getMimeType(String fileName) {
        int dotIndex = fileName.lastIndexOf('.');
        String extension = (dotIndex == -1 || dotIndex == fileName.length() - 1)
            ? ""
            : fileName.substring(dotIndex + 1).toLowerCase(Locale.ROOT);
        return extensionToMimeTypeMap.getOrDefault(extension, "application/octet-stream");
    }
}
