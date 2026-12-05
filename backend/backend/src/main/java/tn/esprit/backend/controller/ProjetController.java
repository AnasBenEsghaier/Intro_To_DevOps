package tn.esprit.backend.controller;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.backend.dto.ProjetDto;
import tn.esprit.backend.service.IProjetService;

import java.util.List;

@RestController
@RequestMapping("/projet")
@AllArgsConstructor
public class ProjetController {

    IProjetService projetService;

    @PostMapping("/add")
    public ProjetDto addProjet(@RequestBody ProjetDto projetDto) {
        return ProjetDto.fromEntity(projetService.addProjet(projetDto.toEntity()));
    }

    @PutMapping("/update")
    public ProjetDto updateProjet(@RequestBody ProjetDto projetDto) {
        return ProjetDto.fromEntity(projetService.updateProjet(projetDto.toEntity()));
    }

    @DeleteMapping("/delete/{id}")
    public void deleteProjet(@PathVariable Long id) {
        projetService.deleteProjet(id);
    }

    @GetMapping("/get/{id}")
    public ProjetDto getProjetById(@PathVariable Long id) {
        return ProjetDto.fromEntity(projetService.getProjetById(id));
    }

    @GetMapping("/all")
    public List<ProjetDto> getAllProjets() {
        return projetService.getAllProjets().stream()
                .map(ProjetDto::fromEntity)
                .toList();
    }
}
