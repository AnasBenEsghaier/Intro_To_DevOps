package tn.esprit.backend.controller;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.backend.dto.ProjetDetailleDto;
import tn.esprit.backend.service.IProjetDetailleService;

import java.util.List;

@RestController
@RequestMapping("/projet-detaille")
@AllArgsConstructor
public class ProjetDetailleController {

    IProjetDetailleService projetDetailleService;

    @PostMapping("/add")
    public ProjetDetailleDto addProjetDetaille(@RequestBody ProjetDetailleDto projetDetailleDto) {
        return ProjetDetailleDto.fromEntity(projetDetailleService.addProjetDetaille(projetDetailleDto.toEntity()));
    }

    @PutMapping("/update")
    public ProjetDetailleDto updateProjetDetaille(@RequestBody ProjetDetailleDto projetDetailleDto) {
        return ProjetDetailleDto.fromEntity(projetDetailleService.updateProjetDetaille(projetDetailleDto.toEntity()));
    }

    @DeleteMapping("/delete/{id}")
    public void deleteProjetDetaille(@PathVariable Long id) {
        projetDetailleService.deleteProjetDetaille(id);
    }

    @GetMapping("/get/{id}")
    public ProjetDetailleDto getProjetDetailleById(@PathVariable Long id) {
        return ProjetDetailleDto.fromEntity(projetDetailleService.getProjetDetailleById(id));
    }

    @GetMapping("/all")
    public List<ProjetDetailleDto> getAllProjetsDetailles() {
        return projetDetailleService.getAllProjetsDetailles().stream()
                .map(ProjetDetailleDto::fromEntity)
                .toList();
    }

    @GetMapping("/by-projet/{projetId}")
    public List<ProjetDetailleDto> getProjetDetaillesByProjet(@PathVariable Long projetId) {
        return projetDetailleService.getProjetDetaillesByProjet(projetId).stream()
                .map(ProjetDetailleDto::fromEntity)
                .toList();
    }

    @PutMapping("/assign-projet/{projetDetailleId}/{projetId}")
    public ProjetDetailleDto assignProjetDetailleToProjet(@PathVariable Long projetDetailleId, @PathVariable Long projetId) {
        return ProjetDetailleDto.fromEntity(projetDetailleService.assignProjetDetailleToProjet(projetDetailleId, projetId));
    }
}
