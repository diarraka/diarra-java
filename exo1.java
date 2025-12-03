import java.util.Scanner;
public class exo1 {
	public static void main(String[] args) {
		// Création d'un objet Scanner pour lire les entrées utilisateur depuis le clavier
	    Scanner scanner = new Scanner(System.in);
	    // Affichage d'un message demandant la taille de la matrice
	    System.out.print("Entrez la taille de la matrice : ");
	    // Lecture de la taille n (nombre de lignes et colonnes)
	    int n = scanner.nextInt();
	    // Création d'une matrice carrée de dimension n x n (tableau 2D)
	    int[][] matrice = new int[n][n];
	    // Remplissage de la matrice
	    System.out.println("\nSaisissez les éléments (les diagonales seront à 0) :");
	    // Boucle pour parcourir les lignes (i = indice de ligne)
	    for (int i = 0; i < n; i++) {
	      // Boucle pour parcourir les colonnes (j = indice de colonne)
	      for (int j = 0; j < n; j++) {
	        // Vérification : l'élément est-il sur une diagonale ?
	        // i == j : diagonale principale (éléments où ligne = colonne)
	        // i + j == n - 1 : diagonale secondaire (anti-diagonale)
	        if (i == j || i + j == n - 1) {
	          // Si l'élément est sur une diagonale, on le met à 0
	          matrice[i][j] = 0;
	        } else {
	          // Sinon, on demande à l'utilisateur de saisir la valeur
	          System.out.print("Élément [" + i + "][" + j + "] : ");
	          matrice[i][j] = scanner.nextInt();
	        }
	      }
	    }
	    // Affichage de la matrice complète
	    System.out.println("\nMatrice carrée :");
	    // Boucle pour afficher chaque ligne
	    for (int i = 0; i < n; i++) {
	      // Boucle pour afficher chaque élément de la ligne
	      for (int j = 0; j < n; j++) {
	        // Affichage de l'élément suivi d'un espace
	        System.out.print(matrice[i][j] + "\t");
	      }
	      // Passage à la ligne suivante après avoir affiché une ligne complète
	      System.out.println();
	    }
	    // Fermeture du scanner pour libérer les ressources
	    scanner.close();
	  }
	}
