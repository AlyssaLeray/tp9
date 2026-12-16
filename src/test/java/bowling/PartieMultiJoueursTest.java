
package bowling;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PartieMultiJoueursTest {

	private static final String[] DEUX_JOUEURS = {"Pierre", "Paul"};

	private IPartieMultiJoueurs partie;

	@BeforeEach
	void setUp() {
		partie = new PartieMultiJoueurs();
	}

	@Test
	void exempleDeLEnonce() {
		assertEquals(tir("Pierre", 1, 1), partie.demarreNouvellePartie(DEUX_JOUEURS));
		assertEquals(tir("Pierre", 1, 2), partie.enregistreLancer(5));
		assertEquals(tir("Paul", 1, 1), partie.enregistreLancer(3));
		assertEquals(tir("Pierre", 2, 1), partie.enregistreLancer(10));
		assertEquals(tir("Pierre", 2, 2), partie.enregistreLancer(7));
		assertEquals(tir("Paul", 2, 1), partie.enregistreLancer(3));
		assertEquals(18, partie.scorePour("Pierre"));
		assertEquals(10, partie.scorePour("Paul"));
	}

	@Test
	void partieCompleteAvecDeuxJoueurs() {
		partie.demarreNouvellePartie(DEUX_JOUEURS);
		// 9 tours : Pierre fait des strikes, Paul n'abat rien
		for (int tour = 1; tour <= 9; tour++) {
			partie.enregistreLancer(10);
			partie.enregistreLancer(0);
			partie.enregistreLancer(0);
		}
		// Dernier tour de Pierre : 3 boules de suite
		assertEquals(tir("Pierre", 10, 2), partie.enregistreLancer(10));
		assertEquals(tir("Pierre", 10, 3), partie.enregistreLancer(10));
		assertEquals(tir("Paul", 10, 1), partie.enregistreLancer(10));
		partie.enregistreLancer(0);
		assertEquals("Partie terminée", partie.enregistreLancer(0));
		assertEquals(300, partie.scorePour("Pierre"));
		assertEquals(0, partie.scorePour("Paul"));
		assertThrows(IllegalStateException.class, () -> partie.enregistreLancer(0));
	}

	@Test
	void unSeulJoueur() {
		partie.demarreNouvellePartie(new String[]{"Pierre"});
		partie.enregistreLancer(4);
		assertEquals(tir("Pierre", 2, 1), partie.enregistreLancer(4));
	}

	@Test
	void uneNouvellePartieRemetLesScoresAZero() {
		partie.demarreNouvellePartie(DEUX_JOUEURS);
		partie.enregistreLancer(5);
		partie.demarreNouvellePartie(new String[]{"Jacques"});
		assertEquals(0, partie.scorePour("Jacques"));
		assertThrows(IllegalArgumentException.class, () -> partie.scorePour("Pierre"));
	}

	@Test
	void joueurInconnu() {
		partie.demarreNouvellePartie(DEUX_JOUEURS);
		IllegalArgumentException erreur = assertThrows(IllegalArgumentException.class,
			() -> partie.scorePour("Jacques"));
		assertEquals("Joueur inconnu", erreur.getMessage());
	}

	@Test
	void lancerAvantLeDemarrage() {
		assertThrows(IllegalArgumentException.class, () -> partie.scorePour("Pierre"));
		assertThrows(IllegalStateException.class, () -> partie.enregistreLancer(5));
	}

	@Test
	void refuseUneListeDeJoueursIncorrecte() {
		assertDemarrageRefuse(null);
		assertDemarrageRefuse(new String[0]);
	}

	@Test
	void unLancerRefuseNeChangePasDeJoueur() {
		partie.demarreNouvellePartie(DEUX_JOUEURS);
		partie.enregistreLancer(6);
		assertThrows(IllegalArgumentException.class, () -> partie.enregistreLancer(5));
		assertEquals(tir("Paul", 1, 1), partie.enregistreLancer(4));
	}

	private void assertDemarrageRefuse(String[] joueurs) {
		assertThrows(IllegalArgumentException.class, () -> partie.demarreNouvellePartie(joueurs));
	}

	private static String tir(String joueur, int tour, int boule) {
		return "Prochain tir : joueur " + joueur + ", tour n° " + tour + ", boule n° " + boule;
	}
}