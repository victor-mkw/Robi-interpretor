package exercice1;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Point;

import graphicLayer.GRect;
import graphicLayer.GSpace;

/**
 * Classe Exercice1_0 :
 * Crée une fenêtre graphique (400x400) avec un rectangle ("robi").
 * Le rectangle fait le tour de la fenêtre en suivant les 4 bords (haut → droite → bas → gauche).
 * À la fin, il retourne au point de départ et change de couleur.
 */
public class Exercice1_0 {
	// Taille de la fenêtre
	Dimension dSpace = new Dimension(400, 400);

	// Espace graphique et rectangle à déplacer
	GSpace space = new GSpace("Exercice 1", dSpace);
	GRect robi = new GRect();

	public Exercice1_0() {
		// Ajout de robi à l'espace graphique
		space.addElement(robi);

		// Définition des coins de la fenêtre
		Point p0 = new Point(0, 0); // coin haut gauche
		Point p1 = new Point(dSpace.width - robi.getWidth(), 0); // haut droit
		Point p2 = new Point(dSpace.width - robi.getWidth(), dSpace.height - robi.getHeight()); // bas droit
		Point p3 = new Point(0, dSpace.height - robi.getHeight()); // bas gauche

		// Position initiale
		robi.setPosition(p0);
		space.open();

		try {
			Point p = robi.getPosition(); // position courante
			int tempsAttente = 300;       // pause entre chaque déplacement

			// Déplacement vers la droite
			while (p.x + robi.getWidth() < dSpace.width) {
				p.x += robi.getWidth();
				robi.setPosition(p);
				Thread.sleep(tempsAttente);
			}

			// Ajustement au coin haut droit
			robi.setPosition(p1);
			p = robi.getPosition();
			Thread.sleep(tempsAttente);

			// Déplacement vers le bas
			while (p.y + robi.getHeight() < dSpace.height) {
				p.y += robi.getHeight();
				robi.setPosition(p);
				Thread.sleep(tempsAttente);
			}

			// Coin bas droit
			robi.setPosition(p2);
			p = robi.getPosition();
			Thread.sleep(tempsAttente);

			// Déplacement vers la gauche
			while (p.x > 0) {
				p.x -= robi.getWidth();
				robi.setPosition(p);
				Thread.sleep(tempsAttente);
			}

			// Coin bas gauche
			robi.setPosition(p3);
			p = robi.getPosition();
			Thread.sleep(tempsAttente);

			// Déplacement vers le haut
			while (p.y > 0) {
				p.y -= robi.getHeight();
				robi.setPosition(p);
				Thread.sleep(tempsAttente);
			}

			// Retour au point de départ + changement de couleur
			robi.setPosition(p0);
			robi.setColor(new Color((int) (Math.random() * 0x1000000)));

		} catch (InterruptedException e) {
			e.printStackTrace(); // gestion d'erreur si le thread est interrompu
		}
	}

	// Méthode main : point d'entrée du programme
	public static void main(String[] args) {
		new Exercice1_0();
	}
}
