package tn.esprit.backend.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.repository.ProjetRepository;
import tn.esprit.backend.service.impl.ProjetServiceImpl;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProjetServiceImplTest {

    @Mock
    ProjetRepository projetRepository;

    @InjectMocks
    ProjetServiceImpl service;

    private Projet projet(Long id) {
        Projet p = new Projet();
        p.setId(id);
        p.setSujet("DevOps");
        return p;
    }

    @Test
    void addProjetSauvegarde() {
        Projet p = projet(null);
        when(projetRepository.save(p)).thenReturn(projet(1L));
        assertThat(service.addProjet(p).getId()).isEqualTo(1L);
    }

    @Test
    void updateProjetSauvegarde() {
        Projet p = projet(1L);
        when(projetRepository.save(p)).thenReturn(p);
        assertThat(service.updateProjet(p)).isSameAs(p);
    }

    @Test
    void deleteProjetSupprime() {
        service.deleteProjet(1L);
        verify(projetRepository).deleteById(1L);
    }

    @Test
    void getProjetByIdTrouve() {
        Projet p = projet(1L);
        when(projetRepository.findById(1L)).thenReturn(Optional.of(p));
        assertThat(service.getProjetById(1L)).isSameAs(p);
    }

    @Test
    void getProjetByIdAbsent() {
        when(projetRepository.findById(9L)).thenReturn(Optional.empty());
        assertThat(service.getProjetById(9L)).isNull();
    }

    @Test
    void getAllProjetsRetourneListe() {
        when(projetRepository.findAll()).thenReturn(List.of(projet(1L)));
        assertThat(service.getAllProjets()).hasSize(1);
    }
}
