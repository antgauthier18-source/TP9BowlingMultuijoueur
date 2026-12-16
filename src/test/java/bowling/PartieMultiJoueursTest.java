package bowling;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PartieMultiJoueursTest {

    private final String[] joueurs = {"Pierre", "Paul"};
    private IPartieMultiJoueurs partie;

    @BeforeEach
    void setUp() {
        partie = new PartieMultiJoueurs();
    }

    @Test
    void deroulementDeLEnonce() {
        assertEquals(tir("Pierre", 1, 1), partie.demarreNouvellePartie(joueurs));
        assertEquals(tir("Pierre", 1, 2), partie.enregistreLancer(5));
        assertEquals(tir("Paul", 1, 1), partie.enregistreLancer(3));
        assertEquals(tir("Pierre", 2, 1), partie.enregistreLancer(10));
        assertEquals(tir("Pierre", 2, 2), partie.enregistreLancer(7));
        assertEquals(tir("Paul", 2, 1), partie.enregistreLancer(3));
        assertEquals(18, partie.scorePour("Pierre"));
        assertEquals(10, partie.scorePour("Paul"));
        var erreur = assertThrows(IllegalArgumentException.class, () -> partie.scorePour("Jacques"));
        assertEquals("Joueur inconnu", erreur.getMessage());
    }

    @Test
    void partieParfaiteADeuxPuisPartieTerminee() {
        partie.demarreNouvellePartie(joueurs);
        for (int i = 0; i < 18; i++) {
            partie.enregistreLancer(10);
        }
        assertEquals(tir("Pierre", 10, 2), partie.enregistreLancer(10));
        assertEquals(tir("Pierre", 10, 3), partie.enregistreLancer(10));
        assertEquals(tir("Paul", 10, 1), partie.enregistreLancer(10));
        partie.enregistreLancer(10);
        partie.enregistreLancer(10);
        assertEquals("Partie terminée", partie.enregistreLancer(10));
        assertEquals(300, partie.scorePour("Pierre"));
        assertEquals(300, partie.scorePour("Paul"));
        assertThrows(IllegalStateException.class, () -> partie.enregistreLancer(0));
    }

    @Test
    void lancerInvalideNeChangeRien() {
        partie.demarreNouvellePartie(joueurs);
        partie.enregistreLancer(6);
        assertThrows(IllegalArgumentException.class, () -> partie.enregistreLancer(5));
        assertThrows(IllegalArgumentException.class, () -> partie.enregistreLancer(-1));
        assertEquals(tir("Paul", 1, 1), partie.enregistreLancer(4));
        assertEquals(10, partie.scorePour("Pierre"));
    }

    @Test
    void nouvellePartieRemetAZero() {
        partie.demarreNouvellePartie(joueurs);
        partie.enregistreLancer(5);
        assertEquals(tir("Marie", 1, 1), partie.demarreNouvellePartie(new String[]{"Marie"}));
        assertEquals(0, partie.scorePour("Marie"));
        assertThrows(IllegalArgumentException.class, () -> partie.scorePour("Pierre"));
    }

    @Test
    void appelsRefuses() {
        assertThrows(IllegalStateException.class, () -> partie.enregistreLancer(1));
        assertThrows(IllegalArgumentException.class, () -> partie.demarreNouvellePartie(null));
        assertThrows(IllegalArgumentException.class, () -> partie.demarreNouvellePartie(new String[0]));
        assertThrows(IllegalArgumentException.class,
                () -> partie.demarreNouvellePartie(new String[]{"Paul", "Paul"}));
    }

    private static String tir(String joueur, int tour, int boule) {
        return "Prochain tir : joueur " + joueur + ", tour n° " + tour + ", boule n° " + boule;
    }
}