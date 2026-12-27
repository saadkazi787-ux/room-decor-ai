package com.roomify.backend;

import java.util.ArrayList;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.CrossOrigin;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin(origins = {"http://localhost:5500", "https://saadkazi787-ux.github.io"})
public class IdeaController {
    record Idea(String name, int price){}

    @GetMapping("/ideas")
    public List<Idea> getIdeas(@RequestParam(defaultValue = "1000") int budget) {
        List<Idea> all = List.of(
            new Idea("Cable clips", 99),
            new Idea("Desk Organizer", 199),
            new Idea("Study posters", 149),
            new Idea("LED Study Lamps", 299)
        );
        List<Idea> filtered = new ArrayList<>();
        int total = 0;
        for(Idea item :all) {
            if(total + item.price <= budget) {
                filtered.add(item);
                total += item.price;
            }
        }

        return filtered;
    
    
    }
}