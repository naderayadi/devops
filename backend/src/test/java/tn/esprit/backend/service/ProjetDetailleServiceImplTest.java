package tn.esprit.backend.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.entity.ProjetDetaille;
import tn.esprit.backend.repository.ProjetDetailleRepository;
import tn.esprit.backend.repository.ProjetRepository;
import tn.esprit.backend.service.impl.ProjetDetailleServiceImpl;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProjetDetailleServiceImplTest {

    @Mock
    ProjetDetailleRepository projetDetailleRepository;
    @Mock
    ProjetRepository projetRepository;

    @InjectMocks
    ProjetDetailleServiceImpl service;

    private ProjetDetaille projetDetaille(Long id) {
        ProjetDetaille p = new ProjetDetaille();
        p.setId(id);
        p.setDescription("Pipeline CI/CD");
        p.setTechnologie("Jenkins");
        p.setCoutProvisoire(1500.0);
        return p;
    }

    @Test
    void addProjetDetailleSauvegarde() {
        ProjetDetaille p = projetDetaille(null);
        when(projetDetailleRepository.save(p)).thenReturn(projetDetaille(1L));
        assertThat(service.addProjetDetaille(p).getId()).isEqualTo(1L);
    }

    @Test
    void updateProjetDetailleSauvegarde() {
        ProjetDetaille p = projetDetaille(1L);
        when(projetDetailleRepository.save(p)).thenReturn(p);
        assertThat(service.updateProjetDetaille(p)).isSameAs(p);
    }

    @Test
    void deleteProjetDetailleSupprime() {
        service.deleteProjetDetaille(1L);
        verify(projetDetailleRepository).deleteById(1L);
    }

    @Test
    void getProjetDetailleByIdTrouve() {
        ProjetDetaille p = projetDetaille(1L);
        when(projetDetailleRepository.findById(1L)).thenReturn(Optional.of(p));
        assertThat(service.getProjetDetailleById(1L)).isSameAs(p);
    }

    @Test
    void getProjetDetailleByIdAbsent() {
        when(projetDetailleRepository.findById(9L)).thenReturn(Optional.empty());
        assertThat(service.getProjetDetailleById(9L)).isNull();
    }

    @Test
    void getAllProjetsDetaillesRetourneListe() {
        when(projetDetailleRepository.findAll()).thenReturn(List.of(projetDetaille(1L)));
        assertThat(service.getAllProjetsDetailles()).hasSize(1);
    }

    @Test
    void getProjetDetaillesByProjetFiltre() {
        when(projetDetailleRepository.findByProjetId(3L)).thenReturn(List.of(projetDetaille(1L), projetDetaille(2L)));
        assertThat(service.getProjetDetaillesByProjet(3L)).hasSize(2);
    }

    @Test
    void assignProjetDetailleToProjetAffecte() {
        ProjetDetaille p = projetDetaille(1L);
        Projet projet = new Projet();
        projet.setId(3L);
        when(projetDetailleRepository.findById(1L)).thenReturn(Optional.of(p));
        when(projetRepository.findById(3L)).thenReturn(Optional.of(projet));
        when(projetDetailleRepository.save(p)).thenReturn(p);

        assertThat(service.assignProjetDetailleToProjet(1L, 3L).getProjet()).isSameAs(projet);
    }
}
