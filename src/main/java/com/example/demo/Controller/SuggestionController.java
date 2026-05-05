package com.example.demo.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.demo.Services.SuggestionService;

@RestController
@CrossOrigin(origins = "http://localhost:5173")
@RequestMapping("/api/suggestion")
public class SuggestionController {

    @Autowired
    private SuggestionService suggestionService;

    @GetMapping("/{userId}")
    public String getSuggestion(@PathVariable int userId) {
        return suggestionService.generateSuggestion(userId);
    }
}