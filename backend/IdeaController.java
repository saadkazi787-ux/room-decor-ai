package com.roomify.backend;

import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class IdeaController {
    record Idea(String name, int price){}

    @GetMapping("/ideas")
    public List<Idea> getIdeas() {
       return List.of(
        new Idea("Cable clips", 99),
        new Idea("Desk Organizer", 199),
        new Idea("Study posters", 149),
        new Idea("LED Study Lamps", 299)
       );
    }
}