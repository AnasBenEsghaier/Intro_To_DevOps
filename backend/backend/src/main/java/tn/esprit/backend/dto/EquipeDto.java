package tn.esprit.backend.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.entity.Equipe;

import java.util.ArrayList;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EquipeDto {

    private Long id;
    private String nom;
    private String specialite;
    private EntrepriseDto entreprise;

    public Equipe toEntity() {
        Entreprise linkedEntreprise = (this.entreprise != null && this.entreprise.getId() != null)
                ? Entreprise.builder().id(this.entreprise.getId()).build()
                : null;
        return Equipe.builder()
                .id(this.id)
                .nom(this.nom)
                .specialite(this.specialite)
                .entreprise(linkedEntreprise)
                .projets(new ArrayList<>())
                .build();
    }

    public static EquipeDto fromEntity(Equipe equipe) {
        if (equipe == null) {
            return null;
        }
        return EquipeDto.builder()
                .id(equipe.getId())
                .nom(equipe.getNom())
                .specialite(equipe.getSpecialite())
                .entreprise(EntrepriseDto.fromEntity(equipe.getEntreprise()))
                .build();
    }
}
