package uz.sd.ragapplangchain4j.config;


import dev.langchain4j.data.segment.TextSegment;
import dev.langchain4j.store.embedding.EmbeddingStore;
import dev.langchain4j.store.embedding.qdrant.QdrantEmbeddingStore;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class QdrantConfig {

    private final AppProperties appProperties;

    public QdrantConfig(AppProperties appProperties) {
        this.appProperties = appProperties;
    }

    @Bean
    public EmbeddingStore<TextSegment> embeddingStore() {
        AppProperties.Qdrant qdrant = appProperties.qdrant();

        return QdrantEmbeddingStore.builder()
                .host(qdrant.host())
                .port(qdrant.port())
                .collectionName(qdrant.collectionName())
                .build();

    }
}
