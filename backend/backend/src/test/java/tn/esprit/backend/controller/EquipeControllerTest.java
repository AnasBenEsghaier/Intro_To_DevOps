package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.dto.EntrepriseDto;
import tn.esprit.backend.dto.EquipeDto;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.service.IEquipeService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class EquipeControllerTest {

    @Mock
    private IEquipeService equipeService;

    @InjectMocks
    private EquipeController equipeController;

    @Test
    void crudAndAssignEndpointsDelegateToService() {
        Entreprise entreprise = Entreprise.builder().id(10L).nom("ESPRIT").build();
        Equipe equipe = Equipe.builder().id(1L).nom("DevOps").specialite("Cloud").entreprise(entreprise).build();
        EquipeDto dto = EquipeDto.builder()
                .id(1L)
                .nom("DevOps")
                .specialite("Cloud")
                .entreprise(EntrepriseDto.builder().id(10L).build())
                .build();

        when(equipeService.addEquipe(any(Equipe.class))).thenReturn(equipe);
        when(equipeService.updateEquipe(any(Equipe.class))).thenReturn(equipe);
        when(equipeService.getEquipeById(1L)).thenReturn(equipe);
        when(equipeService.getEquipeById(99L)).thenReturn(null);
        when(equipeService.getAllEquipes()).thenReturn(List.of(equipe));
        when(equipeService.getEquipesByEntreprise(10L)).thenReturn(List.of(equipe));
        when(equipeService.assignEquipeToEntreprise(1L, 10L)).thenReturn(equipe);
        when(equipeService.assignEquipeToProjet(1L, 5L)).thenReturn(equipe);

        assertEquals("DevOps", equipeController.addEquipe(dto).getNom());
        assertEquals("DevOps", equipeController.updateEquipe(dto).getNom());
        assertEquals(10L, equipeController.getEquipeById(1L).getEntreprise().getId());
        assertNull(equipeController.getEquipeById(99L));
        assertEquals(1, equipeController.getAllEquipes().size());
        assertEquals(1, equipeController.getEquipesByEntreprise(10L).size());
        assertEquals(10L, equipeController.assignEquipeToEntreprise(1L, 10L).getEntreprise().getId());
        assertEquals(1L, equipeController.assignEquipeToProjet(1L, 5L).getId());

        equipeController.deleteEquipe(1L);
        verify(equipeService).deleteEquipe(1L);
    }
}
