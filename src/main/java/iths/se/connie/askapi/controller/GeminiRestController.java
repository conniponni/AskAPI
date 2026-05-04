package iths.se.connie.askapi.controller;

import iths.se.connie.askapi.service.GeminiService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class GeminiRestController {

    private final GeminiService geminiService;

    @GetMapping("/ask")
    public String ask(
            @RequestParam String prompt
    ) {
        return geminiService.askGemini(prompt);
    }
}
