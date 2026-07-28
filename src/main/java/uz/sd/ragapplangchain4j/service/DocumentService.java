package uz.sd.ragapplangchain4j.service;


import dev.langchain4j.data.document.Document;
import dev.langchain4j.data.document.DocumentLoader;
import dev.langchain4j.data.document.DocumentSource;
import dev.langchain4j.data.document.DocumentSplitter;
import dev.langchain4j.data.document.parser.apache.tika.ApacheTikaDocumentParser;
import dev.langchain4j.data.document.source.FileSystemSource;
import dev.langchain4j.data.document.splitter.DocumentSplitters;
import dev.langchain4j.data.segment.TextSegment;
import dev.langchain4j.model.embedding.EmbeddingModel;
import dev.langchain4j.store.embedding.EmbeddingStore;
import dev.langchain4j.store.embedding.EmbeddingStoreIngestor;
import dev.langchain4j.store.embedding.filter.Filter;
import dev.langchain4j.store.embedding.filter.comparison.IsEqualTo;
import lombok.SneakyThrows;
import org.apache.tika.Tika;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;
import uz.sd.ragapplangchain4j.dto.DocumentResponse;
import uz.sd.ragapplangchain4j.entity.DocumentEntity;
import uz.sd.ragapplangchain4j.mapper.DocumentMapper;
import uz.sd.ragapplangchain4j.repository.DocumentRepository;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.List;
import java.util.UUID;

@Service
public class DocumentService {

    private final DocumentRepository documentRepository;

    private final Tika tika = new Tika();

    private final EmbeddingStore<TextSegment> embeddingStore;

    private final EmbeddingModel embeddingModel;

    private final DocumentSplitter splitter = DocumentSplitters.recursive(500, 100);

    private Path destination;

    private static final List<String> ALLOWED_MIME_TYPES = List.of(
            "application/pdf",
            "application/msword",
            "application/vnd.openxmlformats-officedocument.wordprocessingml.document", // .docx
            "text/plain",
            "application/vnd.ms-powerpoint",
            "application/vnd.openxmlformats-officedocument.presentationml.presentation", // .pptx
            "application/vnd.ms-excel",
            "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet" // .xlsx
    );

    public DocumentService(DocumentRepository documentRepository, EmbeddingStore<TextSegment> embeddingStore, EmbeddingModel embeddingModel) {
        this.documentRepository = documentRepository;
        this.embeddingStore = embeddingStore;
        this.embeddingModel = embeddingModel;
        destination = Path.of("/home/abbos/projects/spring-ai/rag-app-langchain4j/src/main/resources/");
    }

    @SneakyThrows
    public void upload(MultipartFile file) {


        if (file == null || file.isEmpty()) {
            throw new RuntimeException();
        }


        String detectedPath = tika.detect(file.getInputStream());


        if (!ALLOWED_MIME_TYPES.contains(detectedPath)) {
            throw new RuntimeException();
        }


        String originalFilename = file.getOriginalFilename();
        String extension = StringUtils.getFilenameExtension(originalFilename);
        String fileUrl = UUID.randomUUID() + "." + extension;

        Path targetPath = destination.resolve(fileUrl).normalize();


        Files.copy(file.getInputStream(), targetPath, StandardCopyOption.REPLACE_EXISTING);


        DocumentEntity documentEntity = DocumentEntity.builder()
                .filename(originalFilename)
                .extension(extension)
                .fileSize(file.getSize())
                .fileUrl(fileUrl)
                .build();

        DocumentEntity savedDocument = documentRepository.save(documentEntity);


        Document document = DocumentLoader.load(FileSystemSource.from(file.getResource().getFile()), new ApacheTikaDocumentParser());


        System.out.println(document);

        document.metadata().put("fileName", originalFilename);
        document.metadata().put("docId", savedDocument.getId());


        EmbeddingStoreIngestor ingestor = EmbeddingStoreIngestor.builder()
                .documentSplitter(splitter)
                .embeddingModel(embeddingModel)
                .embeddingStore(embeddingStore)
                .build();

        ingestor.ingest(document);
    }

    public List<DocumentResponse> getAll() {

        return documentRepository.findAll().stream().map(DocumentMapper::toDto).toList();
    }

    @SneakyThrows
    public Resource download(String fileUrl) {

        Path targetPath = destination.resolve(fileUrl).normalize();

        return new FileSystemResource(targetPath);
    }


    @SneakyThrows
    public void delete(Long id) {

        DocumentEntity documentEntity = documentRepository.findById(id).orElseThrow(() -> new RuntimeException("Document not found with id: " + id));

        embeddingStore.removeAll(new IsEqualTo("docId", documentEntity.getId()));

        Files.deleteIfExists(destination.resolve(documentEntity.getFileUrl()).normalize());

        documentRepository.delete(documentEntity);

    }
}
