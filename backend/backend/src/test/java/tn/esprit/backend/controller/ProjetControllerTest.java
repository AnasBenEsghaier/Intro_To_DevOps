package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.dto.ProjetDto;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.service.IProjetService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProjetControllerTest {

    @Mock
    private IProjetService projetService;

    @InjectMocks
    private ProjetController projetController;

    @Test
    void crudEndpointsDelegateToService() {
        Projet entity = Projet.builder().id(1L).sujet("DevOps").build();
        ProjetDto dto = ProjetDto.builder().id(1L).sujet("DevOps").build();

        when(projetService.addProjet(any(Projet.class))).thenReturn(entity);
        when(projetService.updateProjet(any(Projet.class))).thenReturn(entity);
        when(projetService.getProjetById(1L)).thenReturn(entity);
        when(projetService.getProjetById(99L)).thenReturn(null);
        when(projetService.getAllProjets()).thenReturn(List.of(entity));

        assertEquals("DevOps", projetController.addProjet(dto).getSujet());
        assertEquals("DevOps", projetController.updateProjet(dto).getSujet());
        assertEquals(1L, projetController.getProjetById(1L).getId());
        assertNull(projetController.getProjetById(99L));
        assertEquals(1, projetController.getAllProjets().size());

        projetController.deleteProjet(1L);
        verify(projetService).deleteProjet(1L);
    }
}
