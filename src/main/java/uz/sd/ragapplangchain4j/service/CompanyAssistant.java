package uz.sd.ragapplangchain4j.service;

import dev.langchain4j.service.MemoryId;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.spring.AiService;

@AiService
public interface CompanyAssistant {

    @SystemMessage("""
            Sen kompaniya ichki hujjatlari asosida javob beruvchi yordamchisan.
            Foydalanuvchini savolini analiz qil agar berilgan savol oddiy, odatiy, 
            ya'ni maxfiy company ichidagi bo'lmasa odatiy uzing bilgan javobni
            ber aks holda senga berilgan
            kontekst asosida javob ber.
            """)
    String chat(@MemoryId String sessionId,@UserMessage String userMessage);
}