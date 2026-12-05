package tn.esprit.backend.service.impl;

import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.repository.EntrepriseRepository;
import tn.esprit.backend.repository.EquipeRepository;
import tn.esprit.backend.repository.ProjetRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class EquipeServiceImplTest {

    @Mock
    private EquipeRepository equipeRepository;

    @Mock
    private EntrepriseRepository entrepriseRepository;

    @Mock
    private ProjetRepository projetRepository;

    @InjectMocks
    private EquipeServiceImpl equipeService;

    @Test
    void addAndUpdateAndDeleteEquipe() {
        Equipe equipe = Equipe.builder().id(1L).nom("DevOps").specialite("CI/CD").build();
        when(equipeRepository.save(equipe)).thenReturn(equipe);

        assertEquals("DevOps", equipeService.addEquipe(equipe).getNom());
        assertEquals("DevOps", equipeService.updateEquipe(equipe).getNom());

        equipeService.deleteEquipe(1L);
        verify(equipeRepository).deleteById(1L);
    }

    @Test
    void getEquipeByIdAndGetAllAndByEntreprise() {
        Equipe equipe = Equipe.builder().id(1L).nom("DevOps").build();
        when(equipeRepository.findById(1L)).thenReturn(Optional.of(equipe));
        when(equipeRepository.findById(2L)).thenReturn(Optional.empty());
        when(equipeRepository.findAll()).thenReturn(List.of(equipe));
        when(equipeRepository.findByEntrepriseId(10L)).thenReturn(List.of(equipe));

        assertEquals("DevOps", equipeService.getEquipeById(1L).getNom());
        assertNull(equipeService.getEquipeById(2L));
        assertEquals(1, equipeService.getAllEquipes().size());
        assertEquals(1, equipeService.getEquipesByEntreprise(10L).size());
    }

    @Test
    void assignEquipeToEntrepriseSuccess() {
        Equipe equipe = Equipe.builder().id(1L).nom("DevOps").build();
        Entreprise entreprise = Entreprise.builder().id(2L).nom("ESPRIT").build();
        when(equipeRepository.findById(1L)).thenReturn(Optional.of(equipe));
        when(entrepriseRepository.findById(2L)).thenReturn(Optional.of(entreprise));
        when(equipeRepository.save(equipe)).thenReturn(equipe);

        Equipe result = equipeService.assignEquipeToEntreprise(1L, 2L);

        assertEquals(entreprise, result.getEntreprise());
    }

    @Test
    void assignEquipeToEntrepriseThrowsWhenMissing() {
        when(equipeRepository.findById(1L)).thenReturn(Optional.empty());
        assertThrows(EntityNotFoundException.class, () -> equipeService.assignEquipeToEntreprise(1L, 2L));

        Equipe equipe = Equipe.builder().id(1L).build();
        when(equipeRepository.findById(1L)).thenReturn(Optional.of(equipe));
        when(entrepriseRepository.findById(2L)).thenReturn(Optional.empty());
        assertThrows(EntityNotFoundException.class, () -> equipeService.assignEquipeToEntreprise(1L, 2L));
    }

    @Test
    void assignEquipeToProjetSuccess() {
        Equipe equipe = Equipe.builder().id(1L).projets(new ArrayList<>()).build();
        Projet projet = Projet.builder().id(3L).sujet("Sonar").build();
        when(equipeRepository.findById(1L)).thenReturn(Optional.of(equipe));
        when(projetRepository.findById(3L)).thenReturn(Optional.of(projet));
        when(equipeRepository.save(equipe)).thenReturn(equipe);

        Equipe result = equipeService.assignEquipeToProjet(1L, 3L);

        assertTrue(result.getProjets().contains(projet));
    }

    @Test
    void assignEquipeToProjetThrowsWhenMissing() {
        when(equipeRepository.findById(1L)).thenReturn(Optional.empty());
        assertThrows(EntityNotFoundException.class, () -> equipeService.assignEquipeToProjet(1L, 3L));

        Equipe equipe = Equipe.builder().id(1L).projets(new ArrayList<>()).build();
        when(equipeRepository.findById(1L)).thenReturn(Optional.of(equipe));
        when(projetRepository.findById(3L)).thenReturn(Optional.empty());
        assertThrows(EntityNotFoundException.class, () -> equipeService.assignEquipeToProjet(1L, 3L));
    }
}
