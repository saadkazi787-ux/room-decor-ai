package com.roomify.backend;

import java.util.ArrayList;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.CrossOrigin;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.jdbc.core.JdbcTemplate;

@RestController
@CrossOrigin(origins = {"http://localhost:5500", "https://saadkazi787-ux.github.io"})
public class IdeaController {
    record Idea(String name, int price){}
    private final JdbcTemplate jdbc;

public IdeaController(JdbcTemplate jdbc) {
    this.jdbc = jdbc;
}

    @GetMapping("/ideas")
    public List<Idea> getIdeas(@RequestParam(defaultValue = "1000") int budget) {
        List<Idea> all = jdbc.query(
    "SELECT name, price FROM ideas ORDER BY id",
    (rs, rowNum) -> new Idea(rs.getString("name"), rs.getInt("price"))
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