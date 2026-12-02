package tn.esprit.backend.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.repository.EntrepriseRepository;
import tn.esprit.backend.service.impl.EntrepriseServiceImpl;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class EntrepriseServiceImplTest {

    @Mock
    EntrepriseRepository entrepriseRepository;

    @InjectMocks
    EntrepriseServiceImpl service;

    private Entreprise entreprise(Long id) {
        Entreprise e = new Entreprise();
        e.setId(id);
        e.setNom("ESPRIT");
        e.setAdresse("Tunis");
        return e;
    }

    @Test
    void addEntrepriseSauvegarde() {
        Entreprise e = entreprise(null);
        when(entrepriseRepository.save(e)).thenReturn(entreprise(1L));
        assertThat(service.addEntreprise(e).getId()).isEqualTo(1L);
    }

    @Test
    void updateEntrepriseSauvegarde() {
        Entreprise e = entreprise(1L);
        when(entrepriseRepository.save(e)).thenReturn(e);
        assertThat(service.updateEntreprise(e)).isSameAs(e);
    }

    @Test
    void deleteEntrepriseSupprime() {
        service.deleteEntreprise(1L);
        verify(entrepriseRepository).deleteById(1L);
    }

    @Test
    void getEntrepriseByIdTrouve() {
        Entreprise e = entreprise(1L);
        when(entrepriseRepository.findById(1L)).thenReturn(Optional.of(e));
        assertThat(service.getEntrepriseById(1L)).isSameAs(e);
    }

    @Test
    void getEntrepriseByIdAbsent() {
        when(entrepriseRepository.findById(9L)).thenReturn(Optional.empty());
        assertThat(service.getEntrepriseById(9L)).isNull();
    }

    @Test
    void getAllEntreprisesRetourneListe() {
        when(entrepriseRepository.findAll()).thenReturn(List.of(entreprise(1L), entreprise(2L)));
        assertThat(service.getAllEntreprises()).hasSize(2);
    }
}
