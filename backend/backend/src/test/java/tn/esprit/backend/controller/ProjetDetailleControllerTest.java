package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.dto.ProjetDetailleDto;
import tn.esprit.backend.dto.ProjetDto;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.entity.ProjetDetaille;
import tn.esprit.backend.service.IProjetDetailleService;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProjetDetailleControllerTest {

    @Mock
    private IProjetDetailleService projetDetailleService;

    @InjectMocks
    private ProjetDetailleController projetDetailleController;

    @Test
    void crudAndAssignEndpointsDelegateToService() {
        Projet projet = Projet.builder().id(3L).sujet("CI/CD").build();
        ProjetDetaille entity = ProjetDetaille.builder()
                .id(1L)
                .description("Desc")
                .technologie("Spring Boot")
                .coutProvisoire(500.0)
                .dateDebut(LocalDate.of(2026, 2, 1))
                .projet(projet)
                .build();
        ProjetDetailleDto dto = ProjetDetailleDto.builder()
                .id(1L)
                .description("Desc")
                .technologie("Spring Boot")
                .coutProvisoire(500.0)
                .dateDebut(LocalDate.of(2026, 2, 1))
                .projet(ProjetDto.builder().id(3L).build())
                .build();

        when(projetDetailleService.addProjetDetaille(any(ProjetDetaille.class))).thenReturn(entity);
        when(projetDetailleService.updateProjetDetaille(any(ProjetDetaille.class))).thenReturn(entity);
        when(projetDetailleService.getProjetDetailleById(1L)).thenReturn(entity);
        when(projetDetailleService.getProjetDetailleById(99L)).thenReturn(null);
        when(projetDetailleService.getAllProjetsDetailles()).thenReturn(List.of(entity));
        when(projetDetailleService.getProjetDetaillesByProjet(3L)).thenReturn(List.of(entity));
        when(projetDetailleService.assignProjetDetailleToProjet(1L, 3L)).thenReturn(entity);

        assertEquals("Spring Boot", projetDetailleController.addProjetDetaille(dto).getTechnologie());
        assertEquals("Spring Boot", projetDetailleController.updateProjetDetaille(dto).getTechnologie());
        assertEquals(3L, projetDetailleController.getProjetDetailleById(1L).getProjet().getId());
        assertNull(projetDetailleController.getProjetDetailleById(99L));
        assertEquals(1, projetDetailleController.getAllProjetsDetailles().size());
        assertEquals(1, projetDetailleController.getProjetDetaillesByProjet(3L).size());
        assertEquals(3L, projetDetailleController.assignProjetDetailleToProjet(1L, 3L).getProjet().getId());

        projetDetailleController.deleteProjetDetaille(1L);
        verify(projetDetailleService).deleteProjetDetaille(1L);
    }
}
