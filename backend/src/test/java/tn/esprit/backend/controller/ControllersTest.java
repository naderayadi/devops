package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.dto.EntrepriseRequest;
import tn.esprit.backend.dto.EquipeRequest;
import tn.esprit.backend.dto.ProjetDetailleRequest;
import tn.esprit.backend.dto.ProjetRequest;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.entity.ProjetDetaille;
import tn.esprit.backend.service.IEntrepriseService;
import tn.esprit.backend.service.IEquipeService;
import tn.esprit.backend.service.IProjetDetailleService;
import tn.esprit.backend.service.IProjetService;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ControllersTest {

    @Mock
    IEntrepriseService entrepriseService;
    @Mock
    IEquipeService equipeService;
    @Mock
    IProjetService projetService;
    @Mock
    IProjetDetailleService projetDetailleService;

    @Test
    void entrepriseController() {
        EntrepriseController controller = new EntrepriseController(entrepriseService);
        Entreprise e = new Entreprise();
        when(entrepriseService.addEntreprise(any(Entreprise.class))).thenReturn(e);
        when(entrepriseService.updateEntreprise(any(Entreprise.class))).thenReturn(e);
        when(entrepriseService.getEntrepriseById(1L)).thenReturn(e);
        when(entrepriseService.getAllEntreprises()).thenReturn(List.of(e));

        EntrepriseRequest req = new EntrepriseRequest(1L, "ESPRIT", "Tunis");
        assertThat(controller.addEntreprise(req)).isSameAs(e);
        assertThat(controller.updateEntreprise(req)).isSameAs(e);
        assertThat(controller.getEntrepriseById(1L)).isSameAs(e);
        assertThat(controller.getAllEntreprises()).containsExactly(e);
        controller.deleteEntreprise(1L);
        verify(entrepriseService).deleteEntreprise(1L);
    }

    @Test
    void equipeController() {
        EquipeController controller = new EquipeController(equipeService);
        Equipe e = new Equipe();
        when(equipeService.addEquipe(any(Equipe.class))).thenReturn(e);
        when(equipeService.updateEquipe(any(Equipe.class))).thenReturn(e);
        when(equipeService.getEquipeById(1L)).thenReturn(e);
        when(equipeService.getAllEquipes()).thenReturn(List.of(e));
        when(equipeService.getEquipesByEntreprise(2L)).thenReturn(List.of(e));
        when(equipeService.assignEquipeToEntreprise(1L, 2L)).thenReturn(e);
        when(equipeService.assignEquipeToProjet(1L, 3L)).thenReturn(e);

        EquipeRequest req = new EquipeRequest(1L, "Team A", "Java", null);
        assertThat(controller.addEquipe(req)).isSameAs(e);
        assertThat(controller.updateEquipe(req)).isSameAs(e);
        assertThat(controller.getEquipeById(1L)).isSameAs(e);
        assertThat(controller.getAllEquipes()).containsExactly(e);
        assertThat(controller.getEquipesByEntreprise(2L)).containsExactly(e);
        assertThat(controller.assignEquipeToEntreprise(1L, 2L)).isSameAs(e);
        assertThat(controller.assignEquipeToProjet(1L, 3L)).isSameAs(e);
        controller.deleteEquipe(1L);
        verify(equipeService).deleteEquipe(1L);
    }

    @Test
    void projetController() {
        ProjetController controller = new ProjetController(projetService);
        Projet p = new Projet();
        when(projetService.addProjet(any(Projet.class))).thenReturn(p);
        when(projetService.updateProjet(any(Projet.class))).thenReturn(p);
        when(projetService.getProjetById(1L)).thenReturn(p);
        when(projetService.getAllProjets()).thenReturn(List.of(p));

        ProjetRequest req = new ProjetRequest(1L, "DevOps");
        assertThat(controller.addProjet(req)).isSameAs(p);
        assertThat(controller.updateProjet(req)).isSameAs(p);
        assertThat(controller.getProjetById(1L)).isSameAs(p);
        assertThat(controller.getAllProjets()).containsExactly(p);
        controller.deleteProjet(1L);
        verify(projetService).deleteProjet(1L);
    }

    @Test
    void projetDetailleController() {
        ProjetDetailleController controller = new ProjetDetailleController(projetDetailleService);
        ProjetDetaille p = new ProjetDetaille();
        when(projetDetailleService.addProjetDetaille(any(ProjetDetaille.class))).thenReturn(p);
        when(projetDetailleService.updateProjetDetaille(any(ProjetDetaille.class))).thenReturn(p);
        when(projetDetailleService.getProjetDetailleById(1L)).thenReturn(p);
        when(projetDetailleService.getAllProjetsDetailles()).thenReturn(List.of(p));
        when(projetDetailleService.getProjetDetaillesByProjet(3L)).thenReturn(List.of(p));
        when(projetDetailleService.assignProjetDetailleToProjet(1L, 3L)).thenReturn(p);

        ProjetDetailleRequest req = new ProjetDetailleRequest(1L, "CI/CD", "Jenkins", 100.0, null, null);
        assertThat(controller.addProjetDetaille(req)).isSameAs(p);
        assertThat(controller.updateProjetDetaille(req)).isSameAs(p);
        assertThat(controller.getProjetDetailleById(1L)).isSameAs(p);
        assertThat(controller.getAllProjetsDetailles()).containsExactly(p);
        assertThat(controller.getProjetDetaillesByProjet(3L)).containsExactly(p);
        assertThat(controller.assignProjetDetailleToProjet(1L, 3L)).isSameAs(p);
        controller.deleteProjetDetaille(1L);
        verify(projetDetailleService).deleteProjetDetaille(1L);
    }
}
