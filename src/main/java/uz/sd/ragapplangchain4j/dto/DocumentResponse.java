package uz.sd.ragapplangchain4j.dto;

import java.time.Instant;

public record DocumentResponse(

        Long id,
        String filename,
        String extension,
        Long fileSize,
        String fileUrl,
        Instant createdAt
) {
}
