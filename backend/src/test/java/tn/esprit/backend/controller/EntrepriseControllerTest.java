package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.dto.EntrepriseDto;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.service.IEntrepriseService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class EntrepriseControllerTest {

    @Mock
    private IEntrepriseService entrepriseService;

    @InjectMocks
    private EntrepriseController entrepriseController;

    @Test
    void crudEndpointsDelegateToService() {
        Entreprise entity = Entreprise.builder().id(1L).nom("ESPRIT").adresse("Tunis").build();
        EntrepriseDto dto = EntrepriseDto.builder().id(1L).nom("ESPRIT").adresse("Tunis").build();

        when(entrepriseService.addEntreprise(any(Entreprise.class))).thenReturn(entity);
        when(entrepriseService.updateEntreprise(any(Entreprise.class))).thenReturn(entity);
        when(entrepriseService.getEntrepriseById(1L)).thenReturn(entity);
        when(entrepriseService.getEntrepriseById(99L)).thenReturn(null);
        when(entrepriseService.getAllEntreprises()).thenReturn(List.of(entity));

        assertEquals("ESPRIT", entrepriseController.addEntreprise(dto).getNom());
        assertEquals("ESPRIT", entrepriseController.updateEntreprise(dto).getNom());
        assertEquals(1L, entrepriseController.getEntrepriseById(1L).getId());
        assertNull(entrepriseController.getEntrepriseById(99L));
        assertEquals(1, entrepriseController.getAllEntreprises().size());

        entrepriseController.deleteEntreprise(1L);
        verify(entrepriseService).deleteEntreprise(1L);
    }
}
