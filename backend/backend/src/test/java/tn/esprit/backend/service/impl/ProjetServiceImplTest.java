package tn.esprit.backend.service.impl;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.repository.ProjetRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProjetServiceImplTest {

    @Mock
    private ProjetRepository projetRepository;

    @InjectMocks
    private ProjetServiceImpl projetService;

    @Test
    void crudOperations() {
        Projet projet = Projet.builder().id(1L).sujet("CI/CD").build();
        when(projetRepository.save(projet)).thenReturn(projet);
        when(projetRepository.findById(1L)).thenReturn(Optional.of(projet));
        when(projetRepository.findById(99L)).thenReturn(Optional.empty());
        when(projetRepository.findAll()).thenReturn(List.of(projet));

        assertEquals("CI/CD", projetService.addProjet(projet).getSujet());
        assertEquals("CI/CD", projetService.updateProjet(projet).getSujet());
        assertEquals("CI/CD", projetService.getProjetById(1L).getSujet());
        assertNull(projetService.getProjetById(99L));
        assertEquals(1, projetService.getAllProjets().size());

        projetService.deleteProjet(1L);
        verify(projetRepository).deleteById(1L);
    }
}
