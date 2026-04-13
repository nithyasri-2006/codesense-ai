package org.example;

import org.springframework.web.bind.annotation.*;

@RestController
public class AskController {

    private final RagService ragService = new RagService();

    @GetMapping("/ask")
    public String ask(@RequestParam String question) throws Exception {
        String answer = ragService.generateAnswer(question);

        // Convert markdown to basic HTML
        answer = answer.replace("**", "<b>").replace("\n", "<br>");

        return "<html><body style='font-family:Arial; padding:20px; max-width:800px'>"
                + "<h2>Question: " + question + "</h2>"
                + "<p>" + answer + "</p>"
                + "</body></html>";
    }
}