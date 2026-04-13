package com.example;

import org.example.RagService;  // ← add this import
import org.springframework.stereotype.Controller;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;

@Controller
public class ChatController {

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @PostMapping("/upload")
    public String uploadFile(@RequestParam("file") MultipartFile file, Model model) throws IOException {

        String content = new String(file.getBytes());

        RagService service = new RagService();
        String answer = service.generateAnswer("Explain this Java code:\n" + content);

        model.addAttribute("question", file.getOriginalFilename());
        model.addAttribute("answer", answer);

        return "index";
    }
}