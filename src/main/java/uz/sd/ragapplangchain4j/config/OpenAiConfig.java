package uz.sd.ragapplangchain4j.config;


import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.embedding.EmbeddingModel;
import dev.langchain4j.model.openai.OpenAiChatModel;
import dev.langchain4j.model.openai.OpenAiEmbeddingModel;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenAiConfig {

    private final AppProperties appProperties;

    public OpenAiConfig(AppProperties appProperties) {
        this.appProperties = appProperties;
    }

    @Bean
    public ChatModel chatModel() {
        AppProperties.Ai ai = appProperties.ai();

        return OpenAiChatModel.builder()
                .apiKey(ai.apiKey())
                .baseUrl(ai.baseUrl())
                .modelName(ai.chatModel())
                .temperature(ai.temperature())
                .build();
    }


    @Bean
    public EmbeddingModel embeddingModel() {
        AppProperties.Ai ai = appProperties.ai();

        return OpenAiEmbeddingModel.builder()
                .apiKey(ai.apiKey())
                .baseUrl(ai.baseUrl())
                .modelName(ai.embeddingModel())
                .maxSegmentsPerBatch(10)
                .build();
    }

}
