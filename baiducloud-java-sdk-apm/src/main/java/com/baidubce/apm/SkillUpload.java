package com.baidubce.apm;

import com.baidubce.BceClientException;
import com.baidubce.internal.InternalRequest;
import com.baidubce.util.RequestBodyUtils;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.UUID;

/** Builds a replayable request body. The caller owns the input stream. */
final class SkillUpload {
    private static final int MAX_BYTES = 10 * 1024 * 1024;

    private SkillUpload() {}

    static void fill(InternalRequest request, String key, String value, String description,
                     String fileName, InputStream file) {
        if (value == null || value.isEmpty() || description == null || description.isEmpty() || file == null) {
            throw new IllegalArgumentException(key + ", description and file are required");
        }
        String name = fileName == null ? "skill.zip" : fileName;
        name = name.substring(Math.max(name.lastIndexOf('/'), name.lastIndexOf('\\')) + 1);
        if (!name.toLowerCase(Locale.ROOT).endsWith(".zip") || name.indexOf('\r') >= 0
                || name.indexOf('\n') >= 0 || name.indexOf('\0') >= 0) {
            throw new IllegalArgumentException("Expected a ZIP filename");
        }
        String boundary = "----apm-" + UUID.randomUUID();
        String part = "--" + boundary + "\r\nContent-Disposition: form-data; name=\"";
        ByteArrayOutputStream body = new ByteArrayOutputStream();
        try {
            body.write((part + key + "\"\r\n\r\n" + value + "\r\n"
                    + part + "description\"\r\n\r\n" + description + "\r\n"
                    + part + "file\"; filename=\"" + name.replace("\"", "\\\"") + "\"\r\n"
                    + "Content-Type: application/zip\r\n\r\n").getBytes(StandardCharsets.UTF_8));
            byte[] buffer = new byte[8192];
            int total = 0;
            int count;
            while ((count = file.read(buffer)) != -1) {
                total += count;
                if (total > MAX_BYTES) {
                    throw new IllegalArgumentException("Skill ZIP exceeds 10 MiB");
                }
                body.write(buffer, 0, count);
            }
            if (total == 0) {
                throw new IllegalArgumentException("Skill ZIP is empty");
            }
            body.write(("\r\n--" + boundary + "--\r\n").getBytes(StandardCharsets.US_ASCII));
        } catch (IOException e) {
            throw new BceClientException("Cannot read the Skill ZIP", e);
        }
        RequestBodyUtils.fillPayloadAsByteArray(request, body.toByteArray(), "multipart/form-data; boundary=" + boundary);
    }
}
