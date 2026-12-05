package tn.esprit.backend.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.entity.ProjetDetaille;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProjetDetailleDto {

    private Long id;
    private String description;
    private String technologie;
    private Double coutProvisoire;
    private LocalDate dateDebut;
    private ProjetDto projet;

    public ProjetDetaille toEntity() {
        Projet linkedProjet = (this.projet != null && this.projet.getId() != null)
                ? Projet.builder().id(this.projet.getId()).build()
                : null;
        return ProjetDetaille.builder()
                .id(this.id)
                .description(this.description)
                .technologie(this.technologie)
                .coutProvisoire(this.coutProvisoire)
                .dateDebut(this.dateDebut)
                .projet(linkedProjet)
                .build();
    }

    public static ProjetDetailleDto fromEntity(ProjetDetaille projetDetaille) {
        if (projetDetaille == null) {
            return null;
        }
        return ProjetDetailleDto.builder()
                .id(projetDetaille.getId())
                .description(projetDetaille.getDescription())
                .technologie(projetDetaille.getTechnologie())
                .coutProvisoire(projetDetaille.getCoutProvisoire())
                .dateDebut(projetDetaille.getDateDebut())
                .projet(ProjetDto.fromEntity(projetDetaille.getProjet()))
                .build();
    }
}
