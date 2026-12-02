package tn.esprit.backend.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.repository.EntrepriseRepository;
import tn.esprit.backend.repository.EquipeRepository;
import tn.esprit.backend.repository.ProjetRepository;
import tn.esprit.backend.service.impl.EquipeServiceImpl;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class EquipeServiceImplTest {

    @Mock
    EquipeRepository equipeRepository;
    @Mock
    EntrepriseRepository entrepriseRepository;
    @Mock
    ProjetRepository projetRepository;

    @InjectMocks
    EquipeServiceImpl service;

    private Equipe equipe(Long id) {
        Equipe e = new Equipe();
        e.setId(id);
        e.setNom("Team A");
        e.setSpecialite("Java");
        return e;
    }

    @Test
    void addEquipeSauvegarde() {
        Equipe e = equipe(null);
        when(equipeRepository.save(e)).thenReturn(equipe(1L));
        assertThat(service.addEquipe(e).getId()).isEqualTo(1L);
    }

    @Test
    void updateEquipeSauvegarde() {
        Equipe e = equipe(1L);
        when(equipeRepository.save(e)).thenReturn(e);
        assertThat(service.updateEquipe(e)).isSameAs(e);
    }

    @Test
    void deleteEquipeSupprime() {
        service.deleteEquipe(1L);
        verify(equipeRepository).deleteById(1L);
    }

    @Test
    void getEquipeByIdTrouve() {
        Equipe e = equipe(1L);
        when(equipeRepository.findById(1L)).thenReturn(Optional.of(e));
        assertThat(service.getEquipeById(1L)).isSameAs(e);
    }

    @Test
    void getEquipeByIdAbsent() {
        when(equipeRepository.findById(9L)).thenReturn(Optional.empty());
        assertThat(service.getEquipeById(9L)).isNull();
    }

    @Test
    void getAllEquipesRetourneListe() {
        when(equipeRepository.findAll()).thenReturn(List.of(equipe(1L), equipe(2L)));
        assertThat(service.getAllEquipes()).hasSize(2);
    }

    @Test
    void getEquipesByEntrepriseFiltre() {
        when(equipeRepository.findByEntrepriseId(5L)).thenReturn(List.of(equipe(1L)));
        assertThat(service.getEquipesByEntreprise(5L)).hasSize(1);
    }

    @Test
    void assignEquipeToEntrepriseAffecte() {
        Equipe e = equipe(1L);
        Entreprise ent = new Entreprise();
        ent.setId(5L);
        when(equipeRepository.findById(1L)).thenReturn(Optional.of(e));
        when(entrepriseRepository.findById(5L)).thenReturn(Optional.of(ent));
        when(equipeRepository.save(e)).thenReturn(e);

        assertThat(service.assignEquipeToEntreprise(1L, 5L).getEntreprise()).isSameAs(ent);
    }

    @Test
    void assignEquipeToProjetAjouteProjet() {
        Equipe e = equipe(1L);
        Projet p = new Projet();
        p.setId(7L);
        when(equipeRepository.findById(1L)).thenReturn(Optional.of(e));
        when(projetRepository.findById(7L)).thenReturn(Optional.of(p));
        when(equipeRepository.save(e)).thenReturn(e);

        assertThat(service.assignEquipeToProjet(1L, 7L).getProjets()).containsExactly(p);
    }
}
