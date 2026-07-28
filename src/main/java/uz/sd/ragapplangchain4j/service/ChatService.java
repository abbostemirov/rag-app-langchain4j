package uz.sd.ragapplangchain4j.service;


import dev.langchain4j.data.embedding.Embedding;
import dev.langchain4j.data.segment.TextSegment;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.embedding.EmbeddingModel;
import dev.langchain4j.store.embedding.EmbeddingMatch;
import dev.langchain4j.store.embedding.EmbeddingSearchRequest;
import dev.langchain4j.store.embedding.EmbeddingSearchResult;
import dev.langchain4j.store.embedding.EmbeddingStore;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ChatService {


    public final ChatModel chatModel;
    private final EmbeddingStore<TextSegment> embeddingStore;
    private final EmbeddingModel embeddingModel;

    public ChatService(ChatModel chatModel, EmbeddingStore<TextSegment> embeddingStore, EmbeddingModel embeddingModel) {
        this.chatModel = chatModel;
        this.embeddingStore = embeddingStore;
        this.embeddingModel = embeddingModel;
    }


    public String chat(String userMessage) {


        Embedding queryEmbedding = embeddingModel.embed(userMessage).content();


        EmbeddingSearchRequest searchRequest = EmbeddingSearchRequest.builder()
                .queryEmbedding(queryEmbedding)
                .maxResults(5)
                .minScore(0.6)
                .build();


        EmbeddingSearchResult<TextSegment> result = embeddingStore.search(searchRequest);

        String context = result
                .matches()
                .stream()
                .map(match -> match.embedded().text())
                .collect(Collectors.joining("\n\n---\n\n"));


        String prompt = """
                Quyidagi hujjatlardan olingan ma'lumotlar asosida foydalanuvchi savoliga javob ber.
                Agar javob hujjatlarda bo'lmasa, O'zing bilgan malumotlar bo'yicha javob ber.

                Hujjatlar:
                %s

                Savol: %s
                """.formatted(context, userMessage);

        return chatModel.chat(prompt);
    }
}
