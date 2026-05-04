package iths.se.connie.askapi.controller;


import iths.se.connie.askapi.model.ChatMessage;
import iths.se.connie.askapi.repository.ChatMessageRepository;
import iths.se.connie.askapi.service.GeminiService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequiredArgsConstructor
public class WebController {

    private final GeminiService geminiService;
    private final ChatMessageRepository chatMessageRepository;

    @GetMapping("/")
    public String home() {
        return "home";
    }

    @PostMapping("/ask")
    public String ask(
            @RequestParam String prompt, Model model)
    {
        String answer =
                geminiService.askGemini(prompt);

        ChatMessage chatMessage = new ChatMessage();

        chatMessage.setQuestion(prompt);
        chatMessage.setAnswer(answer);

      chatMessageRepository.save(chatMessage);

        model.addAttribute("answer", answer);

        return "home";
    }

    @GetMapping("/history")
    public String history (Model model) {
        model.addAttribute("messages", chatMessageRepository.findAll()
        );

        return "history";
    }
}

