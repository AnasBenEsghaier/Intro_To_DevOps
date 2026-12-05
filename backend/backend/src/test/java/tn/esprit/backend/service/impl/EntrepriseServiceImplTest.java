package tn.esprit.backend.service.impl;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.repository.EntrepriseRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class EntrepriseServiceImplTest {

    @Mock
    private EntrepriseRepository entrepriseRepository;

    @InjectMocks
    private EntrepriseServiceImpl entrepriseService;

    @Test
    void addEntrepriseSavesAndReturns() {
        Entreprise entreprise = Entreprise.builder().nom("ESPRIT").adresse("Tunis").build();
        Entreprise saved = Entreprise.builder().id(1L).nom("ESPRIT").adresse("Tunis").build();
        when(entrepriseRepository.save(entreprise)).thenReturn(saved);

        Entreprise result = entrepriseService.addEntreprise(entreprise);

        assertEquals(1L, result.getId());
        assertEquals("ESPRIT", result.getNom());
        verify(entrepriseRepository).save(entreprise);
    }

    @Test
    void updateEntrepriseSavesAndReturns() {
        Entreprise entreprise = Entreprise.builder().id(1L).nom("ESPRIT Updated").adresse("Ariana").build();
        when(entrepriseRepository.save(entreprise)).thenReturn(entreprise);

        Entreprise result = entrepriseService.updateEntreprise(entreprise);

        assertEquals("ESPRIT Updated", result.getNom());
        verify(entrepriseRepository).save(entreprise);
    }

    @Test
    void deleteEntrepriseDeletesById() {
        entrepriseService.deleteEntreprise(1L);
        verify(entrepriseRepository).deleteById(1L);
    }

    @Test
    void getEntrepriseByIdReturnsEntityWhenFound() {
        Entreprise entreprise = Entreprise.builder().id(1L).nom("ESPRIT").build();
        when(entrepriseRepository.findById(1L)).thenReturn(Optional.of(entreprise));

        Entreprise result = entrepriseService.getEntrepriseById(1L);

        assertEquals("ESPRIT", result.getNom());
    }

    @Test
    void getEntrepriseByIdReturnsNullWhenMissing() {
        when(entrepriseRepository.findById(99L)).thenReturn(Optional.empty());

        Entreprise result = entrepriseService.getEntrepriseById(99L);

        assertNull(result);
    }

    @Test
    void getAllEntreprisesReturnsList() {
        List<Entreprise> list = List.of(Entreprise.builder().id(1L).nom("A").build());
        when(entrepriseRepository.findAll()).thenReturn(list);

        List<Entreprise> result = entrepriseService.getAllEntreprises();

        assertEquals(1, result.size());
    }
}
