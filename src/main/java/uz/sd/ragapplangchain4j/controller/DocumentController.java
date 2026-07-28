package uz.sd.ragapplangchain4j.controller;


import lombok.SneakyThrows;
import org.springframework.core.io.Resource;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import uz.sd.ragapplangchain4j.dto.DocumentResponse;
import uz.sd.ragapplangchain4j.service.DocumentService;

import java.nio.file.Files;
import java.util.List;

@RestController
@RequestMapping("/api/v1/documents")
public class DocumentController {


    private final DocumentService documentService;

    public DocumentController(DocumentService documentService) {
        this.documentService = documentService;
    }

    @PostMapping(value = "/upload", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<Void> upload(@RequestParam MultipartFile file) {

        documentService.upload(file);

        return ResponseEntity.ok().build();
    }


    @GetMapping
    public List<DocumentResponse> getAll() {

        return documentService.getAll();
    }


    @GetMapping(value = "/download/{fileUrl}")
    @SneakyThrows
    public ResponseEntity<Resource> download(@PathVariable String fileUrl) {

        Resource resource = documentService.download(fileUrl);


        String contentType = Files.probeContentType(resource.getFile().toPath());

        if (contentType == null) {
            contentType = "application/octet-stream";
        }


        return ResponseEntity.ok()
                .contentType(MediaType.parseMediaType(contentType))
                .header("Content-Disposition", "attachment; filename=" + resource.getFilename())
                .body(resource);
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {

        documentService.delete(id);

        return ResponseEntity.ok().build();
    }
}
