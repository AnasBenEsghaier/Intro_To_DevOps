package tn.esprit.backend.controller;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.backend.dto.EquipeDto;
import tn.esprit.backend.service.IEquipeService;

import java.util.List;

@RestController
@RequestMapping("/equipe")
@AllArgsConstructor
public class EquipeController {

    IEquipeService equipeService;

    @PostMapping("/add")
    public EquipeDto addEquipe(@RequestBody EquipeDto equipeDto) {
        return EquipeDto.fromEntity(equipeService.addEquipe(equipeDto.toEntity()));
    }

    @PutMapping("/update")
    public EquipeDto updateEquipe(@RequestBody EquipeDto equipeDto) {
        return EquipeDto.fromEntity(equipeService.updateEquipe(equipeDto.toEntity()));
    }

    @DeleteMapping("/delete/{id}")
    public void deleteEquipe(@PathVariable Long id) {
        equipeService.deleteEquipe(id);
    }

    @GetMapping("/get/{id}")
    public EquipeDto getEquipeById(@PathVariable Long id) {
        return EquipeDto.fromEntity(equipeService.getEquipeById(id));
    }

    @GetMapping("/all")
    public List<EquipeDto> getAllEquipes() {
        return equipeService.getAllEquipes().stream()
                .map(EquipeDto::fromEntity)
                .toList();
    }

    @GetMapping("/by-entreprise/{entrepriseId}")
    public List<EquipeDto> getEquipesByEntreprise(@PathVariable Long entrepriseId) {
        return equipeService.getEquipesByEntreprise(entrepriseId).stream()
                .map(EquipeDto::fromEntity)
                .toList();
    }

    @PutMapping("/assign-entreprise/{equipeId}/{entrepriseId}")
    public EquipeDto assignEquipeToEntreprise(@PathVariable Long equipeId, @PathVariable Long entrepriseId) {
        return EquipeDto.fromEntity(equipeService.assignEquipeToEntreprise(equipeId, entrepriseId));
    }

    @PutMapping("/assign-projet/{equipeId}/{projetId}")
    public EquipeDto assignEquipeToProjet(@PathVariable Long equipeId, @PathVariable Long projetId) {
        return EquipeDto.fromEntity(equipeService.assignEquipeToProjet(equipeId, projetId));
    }
}
