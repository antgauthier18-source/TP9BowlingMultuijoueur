package bowling;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class PartieMultiJoueurs implements IPartieMultiJoueurs {

    private final Map<String, PartieMonoJoueur> parties = new LinkedHashMap<>();
    private List<String> joueurs = List.of();
    private int indexCourant;

    @Override
    public String demarreNouvellePartie(String[] nomsDesJoueurs) {
        if (nomsDesJoueurs == null || nomsDesJoueurs.length == 0) {
            throw new IllegalArgumentException("Il faut au moins un joueur");
        }
        if (List.of(nomsDesJoueurs).stream().distinct().count() < nomsDesJoueurs.length) {
            throw new IllegalArgumentException("Les noms des joueurs doivent être différents");
        }
        joueurs = List.of(nomsDesJoueurs);
        parties.clear();
        joueurs.forEach(nom -> parties.put(nom, new PartieMonoJoueur()));
        indexCourant = 0;
        return prochainTir();
    }

    @Override
    public String enregistreLancer(int nombreDeQuillesAbattues) {
        if (joueurs.isEmpty()) {
            throw new IllegalStateException("La partie n'est pas démarrée");
        }
        boolean memeJoueur = partieCourante().enregistreLancer(nombreDeQuillesAbattues);
        if (!memeJoueur) {
            indexCourant = (indexCourant + 1) % joueurs.size();
        }
        return prochainTir();
    }

    @Override
    public int scorePour(String nomDuJoueur) {
        PartieMonoJoueur partie = parties.get(nomDuJoueur);
        if (partie == null) {
            throw new IllegalArgumentException("Joueur inconnu");
        }
        return partie.score();
    }

    private PartieMonoJoueur partieCourante() {
        return parties.get(joueurs.get(indexCourant));
    }

    private String prochainTir() {
        PartieMonoJoueur partie = partieCourante();
        if (partie.estTerminee()) {
            return "Partie terminée";
        }
        return "Prochain tir : joueur %s, tour n° %d, boule n° %d".formatted(
                joueurs.get(indexCourant), partie.numeroTourCourant(), partie.numeroProchainLancer());
    }
}