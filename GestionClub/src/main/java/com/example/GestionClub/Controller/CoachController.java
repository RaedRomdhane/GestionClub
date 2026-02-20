package com.example.GestionClub.Controller;


import com.example.GestionClub.Model.Coach;
import com.example.GestionClub.Services.CoachService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/coaches")
public class CoachController {
    private final CoachService coachService;

    @Autowired
    public CoachController(CoachService coachService) {
        this.coachService = coachService;
    }

    @GetMapping
    public List<Coach> getAllCoaches() {
        return coachService.getAllCoaches();
    }

    @GetMapping("/{codeCo}")
    public ResponseEntity<Coach> getCoachById(@PathVariable String codeCo) {
        return coachService.getCoachById(codeCo)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Coach createCoach(@RequestBody Coach coach) {
        return coachService.createCoach(coach);
    }

    @PutMapping("/{codeCo}")
    public Coach updateCoach(@PathVariable String codeCo, @RequestBody Coach coachDetails) {
        return coachService.updateCoach(codeCo, coachDetails);
    }

    @DeleteMapping("/{codeCo}")
    public ResponseEntity<?> deleteCoach(@PathVariable String codeCo) {
        coachService.deleteCoach(codeCo);
        return ResponseEntity.ok().build();
    }
}