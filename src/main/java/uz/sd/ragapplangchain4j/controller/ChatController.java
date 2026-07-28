package uz.sd.ragapplangchain4j.controller;


import org.apache.poi.hssf.record.chart.SeriesChartGroupIndexRecord;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import uz.sd.ragapplangchain4j.service.ChatService;
import uz.sd.ragapplangchain4j.service.CompanyAssistant;

@RestController
@RequestMapping("/api/v1/chat")
public class ChatController {



    private final ChatService chatService;
    private final CompanyAssistant companyAssistant;

    public ChatController(ChatService chatService, CompanyAssistant companyAssistant) {
        this.chatService = chatService;
        this.companyAssistant = companyAssistant;
    }

    @GetMapping
    public String chat(@RequestParam String message) {
//        return chatService.chat(message);
        return companyAssistant.chat(message);
    }
}
