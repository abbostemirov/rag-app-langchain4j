package uz.sd.ragapplangchain4j.mapper;


import uz.sd.ragapplangchain4j.dto.DocumentResponse;
import uz.sd.ragapplangchain4j.entity.DocumentEntity;

public abstract class DocumentMapper {


    public static DocumentResponse toDto(DocumentEntity document) {

        return new DocumentResponse(
                document.getId(),
                document.getFilename(),
                document.getExtension(),
                document.getFileSize(),
                document.getFileUrl(),
                document.getCreatedAt());
    }
}
