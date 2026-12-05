package tn.esprit.backend.service.impl;

import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.entity.ProjetDetaille;
import tn.esprit.backend.repository.ProjetDetailleRepository;
import tn.esprit.backend.repository.ProjetRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProjetDetailleServiceImplTest {

    @Mock
    private ProjetDetailleRepository projetDetailleRepository;

    @Mock
    private ProjetRepository projetRepository;

    @InjectMocks
    private ProjetDetailleServiceImpl projetDetailleService;

    @Test
    void crudOperations() {
        ProjetDetaille pd = ProjetDetaille.builder()
                .id(1L)
                .description("Desc")
                .technologie("Spring")
                .coutProvisoire(1000.0)
                .dateDebut(LocalDate.of(2026, 1, 1))
                .build();
        when(projetDetailleRepository.save(pd)).thenReturn(pd);
        when(projetDetailleRepository.findById(1L)).thenReturn(Optional.of(pd));
        when(projetDetailleRepository.findById(99L)).thenReturn(Optional.empty());
        when(projetDetailleRepository.findAll()).thenReturn(List.of(pd));
        when(projetDetailleRepository.findByProjetId(2L)).thenReturn(List.of(pd));

        assertEquals("Desc", projetDetailleService.addProjetDetaille(pd).getDescription());
        assertEquals("Desc", projetDetailleService.updateProjetDetaille(pd).getDescription());
        assertEquals("Spring", projetDetailleService.getProjetDetailleById(1L).getTechnologie());
        assertNull(projetDetailleService.getProjetDetailleById(99L));
        assertEquals(1, projetDetailleService.getAllProjetsDetailles().size());
        assertEquals(1, projetDetailleService.getProjetDetaillesByProjet(2L).size());

        projetDetailleService.deleteProjetDetaille(1L);
        verify(projetDetailleRepository).deleteById(1L);
    }

    @Test
    void assignProjetDetailleToProjetSuccess() {
        ProjetDetaille pd = ProjetDetaille.builder().id(1L).build();
        Projet projet = Projet.builder().id(2L).sujet("DevOps").build();
        when(projetDetailleRepository.findById(1L)).thenReturn(Optional.of(pd));
        when(projetRepository.findById(2L)).thenReturn(Optional.of(projet));
        when(projetDetailleRepository.save(pd)).thenReturn(pd);

        ProjetDetaille result = projetDetailleService.assignProjetDetailleToProjet(1L, 2L);

        assertEquals(projet, result.getProjet());
    }

    @Test
    void assignProjetDetailleToProjetThrowsWhenMissing() {
        when(projetDetailleRepository.findById(1L)).thenReturn(Optional.empty());
        assertThrows(EntityNotFoundException.class,
                () -> projetDetailleService.assignProjetDetailleToProjet(1L, 2L));

        ProjetDetaille pd = ProjetDetaille.builder().id(1L).build();
        when(projetDetailleRepository.findById(1L)).thenReturn(Optional.of(pd));
        when(projetRepository.findById(2L)).thenReturn(Optional.empty());
        assertThrows(EntityNotFoundException.class,
                () -> projetDetailleService.assignProjetDetailleToProjet(1L, 2L));
    }
}
