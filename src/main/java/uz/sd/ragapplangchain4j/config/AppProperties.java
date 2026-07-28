package uz.sd.ragapplangchain4j.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "app")
public record AppProperties(
        Ai ai,
        Qdrant qdrant
) {

    public record Ai(
            String apiKey,
            String baseUrl,
            String chatModel,
            String embeddingModel,
            Double temperature
    ) {
    }

    public record Qdrant(
            String host,
            Integer port,
            String collectionName
    ) {
    }
}
