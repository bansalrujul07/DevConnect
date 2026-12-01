package com.devconnect.DevConnect.controller;

import com.devconnect.DevConnect.model.Developer;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;


@RestController
@RequestMapping("/api/v1/developers")
public class DeveloperController {

    // ─── In-Memory Storage ────────────────────────────────────────
    // ConcurrentHashMap is thread-safe — safe for concurrent requests
    // AtomicLong is thread-safe for ID generation
    // WARNING: All data is lost when the server restarts!
    private final Map<Long, Developer> developerStore = new ConcurrentHashMap<>();
    private final AtomicLong idCounter = new AtomicLong(1);

    @GetMapping("/api/v1/developers/{id}")
    public Developer getDeveloperById(@PathVariable Long id) { 
        if(!developerStore.containsKey(id)){
            return new Developer();
        }
        return developerStore.get(id);
    }

    // GET /api/v1/developes/search?skill=Java&city=Bangalore&count=15
    @GetMapping("/api/v1/developers/search")
    public List<Developer> getDevelopersBySkill(
            @RequestParam(required = false) String skill,
            @RequestParam(defaultValue = "10")int count) {
        List<Developer> result = new ArrayList<>();
        for(Developer developer : developerStore.values()){
            if(developer.getSkills().contains(skill)){
                result.add(developer);
            }
        }
        return result;
    }

    @PostMapping("/api/v1/developers")
    public Developer creatDeveloper(@RequestBody Developer developer) {
        developer.setId(counter.getAndIncrement());
        if(counter.getId() > 3){
            developer.addSkill("React");
            developer.addSkill("Java");
        }
        developer.addSkill("JavaScript");
        developer.addSkill("Python");
        developer.addSkill("Flask");
        developerStore.put(developer.getId(), developer);
        return developer;
    }
}
