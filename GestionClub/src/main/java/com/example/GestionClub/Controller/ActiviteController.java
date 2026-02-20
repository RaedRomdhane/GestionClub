package com.example.GestionClub.Controller;


import com.example.GestionClub.Model.Activite;
import com.example.GestionClub.Services.ActiviteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/activites")
public class ActiviteController {
    private final ActiviteService activiteService;

    @Autowired
    public ActiviteController(ActiviteService activiteService) {
        this.activiteService = activiteService;
    }

    @GetMapping
    public List<Activite> getAllActivites() {
        return activiteService.getAllActivites();
    }

    @GetMapping("/{codeAct}")
    public ResponseEntity<Activite> getActiviteById(@PathVariable String codeAct) {
        return activiteService.getActiviteById(codeAct)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Activite createActivite(@RequestBody Activite activite) {
        return activiteService.createActivite(activite);
    }

    @PutMapping("/{codeAct}")
    public Activite updateActivite(@PathVariable String codeAct, @RequestBody Activite activiteDetails) {
        return activiteService.updateActivite(codeAct, activiteDetails);
    }

    @DeleteMapping("/{codeAct}")
    public ResponseEntity<?> deleteActivite(@PathVariable String codeAct) {
        activiteService.deleteActivite(codeAct);
        return ResponseEntity.ok().build();
    }
}