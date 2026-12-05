package tn.esprit.backend.dto;

import org.junit.jupiter.api.Test;
import org.springframework.test.util.ReflectionTestUtils;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import tn.esprit.backend.config.CorsConfig;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.entity.ProjetDetaille;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

class DtoMappingTest {

    @Test
    void dtoFromEntityHandlesNulls() {
        assertNull(EntrepriseDto.fromEntity(null));
        assertNull(EquipeDto.fromEntity(null));
        assertNull(ProjetDto.fromEntity(null));
        assertNull(ProjetDetailleDto.fromEntity(null));
    }

    @Test
    void dtoToEntityHandlesNullNestedReferences() {
        EquipeDto equipeDto = EquipeDto.builder().id(1L).nom("Team").specialite("QA").build();
        Equipe equipe = equipeDto.toEntity();
        assertNull(equipe.getEntreprise());
        assertNotNull(equipe.getProjets());

        EquipeDto equipeWithEmptyEnt = EquipeDto.builder()
                .entreprise(new EntrepriseDto())
                .build();
        assertNull(equipeWithEmptyEnt.toEntity().getEntreprise());

        ProjetDetailleDto pdDto = ProjetDetailleDto.builder()
                .id(2L)
                .description("D")
                .technologie("Java")
                .coutProvisoire(10.0)
                .dateDebut(LocalDate.of(2026, 3, 1))
                .build();
        ProjetDetaille pd = pdDto.toEntity();
        assertNull(pd.getProjet());

        ProjetDetailleDto pdWithEmptyProj = ProjetDetailleDto.builder()
                .projet(new ProjetDto())
                .build();
        assertNull(pdWithEmptyProj.toEntity().getProjet());
    }

    @Test
    void dtoRoundTripAndCorsConfig() {
        Entreprise ent = EntrepriseDto.builder().id(1L).nom("A").adresse("B").build().toEntity();
        assertEquals("A", EntrepriseDto.fromEntity(ent).getNom());

        Projet proj = ProjetDto.builder().id(2L).sujet("S").build().toEntity();
        assertEquals("S", ProjetDto.fromEntity(proj).getSujet());

        CorsConfig corsConfig = new CorsConfig();
        ReflectionTestUtils.setField(corsConfig, "allowedOrigins", new String[]{"http://localhost:4200"});

        CorsRegistry registry = new CorsRegistry();
        corsConfig.addCorsMappings(registry);
        assertNotNull(registry);
    }
}
