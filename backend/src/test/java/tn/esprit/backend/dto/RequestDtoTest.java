package tn.esprit.backend.dto;

import org.junit.jupiter.api.Test;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.entity.ProjetDetaille;

import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;

class RequestDtoTest {

    @Test
    void entrepriseRequestToEntity() {
        Entreprise e = new EntrepriseRequest(1L, "ESPRIT", "Tunis").toEntity();
        assertThat(e.getId()).isEqualTo(1L);
        assertThat(e.getNom()).isEqualTo("ESPRIT");
        assertThat(e.getAdresse()).isEqualTo("Tunis");
    }

    @Test
    void projetRequestToEntity() {
        Projet p = new ProjetRequest(2L, "DevOps").toEntity();
        assertThat(p.getId()).isEqualTo(2L);
        assertThat(p.getSujet()).isEqualTo("DevOps");
    }

    @Test
    void equipeRequestAvecEntreprise() {
        Equipe e = new EquipeRequest(3L, "Team A", "Java", new RefId(5L)).toEntity();
        assertThat(e.getNom()).isEqualTo("Team A");
        assertThat(e.getSpecialite()).isEqualTo("Java");
        assertThat(e.getEntreprise().getId()).isEqualTo(5L);
    }

    @Test
    void equipeRequestSansEntreprise() {
        assertThat(new EquipeRequest(3L, "Team A", "Java", null).toEntity().getEntreprise()).isNull();
        assertThat(new EquipeRequest(3L, "Team A", "Java", new RefId(null)).toEntity().getEntreprise()).isNull();
    }

    @Test
    void projetDetailleRequestAvecProjet() {
        LocalDate date = LocalDate.of(2026, 12, 2);
        ProjetDetaille p = new ProjetDetailleRequest(4L, "CI/CD", "Jenkins", 1500.0, date, new RefId(2L)).toEntity();
        assertThat(p.getDescription()).isEqualTo("CI/CD");
        assertThat(p.getTechnologie()).isEqualTo("Jenkins");
        assertThat(p.getCoutProvisoire()).isEqualTo(1500.0);
        assertThat(p.getDateDebut()).isEqualTo(date);
        assertThat(p.getProjet().getId()).isEqualTo(2L);
    }

    @Test
    void projetDetailleRequestSansProjet() {
        assertThat(new ProjetDetailleRequest(4L, "d", "t", 1.0, null, null).toEntity().getProjet()).isNull();
        assertThat(new ProjetDetailleRequest(4L, "d", "t", 1.0, null, new RefId(null)).toEntity().getProjet()).isNull();
    }
}
