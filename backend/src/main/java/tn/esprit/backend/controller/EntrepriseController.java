package tn.esprit.backend.controller;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.backend.dto.EntrepriseDto;
import tn.esprit.backend.service.IEntrepriseService;

import java.util.List;

@RestController
@RequestMapping("/entreprise")
@AllArgsConstructor
public class EntrepriseController {

    IEntrepriseService entrepriseService;

    @PostMapping("/add")
    public EntrepriseDto addEntreprise(@RequestBody EntrepriseDto entrepriseDto) {
        return EntrepriseDto.fromEntity(entrepriseService.addEntreprise(entrepriseDto.toEntity()));
    }

    @PutMapping("/update")
    public EntrepriseDto updateEntreprise(@RequestBody EntrepriseDto entrepriseDto) {
        return EntrepriseDto.fromEntity(entrepriseService.updateEntreprise(entrepriseDto.toEntity()));
    }

    @DeleteMapping("/delete/{id}")
    public void deleteEntreprise(@PathVariable Long id) {
        entrepriseService.deleteEntreprise(id);
    }

    @GetMapping("/get/{id}")
    public EntrepriseDto getEntrepriseById(@PathVariable Long id) {
        return EntrepriseDto.fromEntity(entrepriseService.getEntrepriseById(id));
    }

    @GetMapping("/all")
    public List<EntrepriseDto> getAllEntreprises() {
        return entrepriseService.getAllEntreprises().stream()
                .map(EntrepriseDto::fromEntity)
                .toList();
    }
}
