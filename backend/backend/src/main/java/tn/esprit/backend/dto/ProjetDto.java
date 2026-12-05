package tn.esprit.backend.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import tn.esprit.backend.entity.Projet;

import java.util.ArrayList;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProjetDto {

    private Long id;
    private String sujet;

    public Projet toEntity() {
        return Projet.builder()
                .id(this.id)
                .sujet(this.sujet)
                .equipes(new ArrayList<>())
                .projetsDetailles(new ArrayList<>())
                .build();
    }

    public static ProjetDto fromEntity(Projet projet) {
        if (projet == null) {
            return null;
        }
        return ProjetDto.builder()
                .id(projet.getId())
                .sujet(projet.getSujet())
                .build();
    }
}
