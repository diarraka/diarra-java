import java.util.Arrays;
import java.util.Scanner;
public class exo2 {
	public static void main(String[] args) {
		 // Création d'un objet Scanner pour lire les entrées utilisateur
	    Scanner scanner = new Scanner(System.in);
	    // Demande et lecture de la taille du tableau
	    System.out.print("Entrez la taille du tableau : ");
	    int n = scanner.nextInt();
	    // Création d'un tableau d'entiers de taille n
	    int[] tableau = new int[n];
	    // Remplissage du tableau avec les valeurs saisies par l'utilisateur
	    for (int i = 0; i < n; i++) {
	      System.out.print("Entrez l'élément " + (i + 1) + " : ");
	      tableau[i] = scanner.nextInt();
	    }
	    // Demande et lecture de la valeur k (pour rechercher la valeur la plus proche)
	    System.out.print("Entrez la valeur k : ");
	    int k = scanner.nextInt();
	    // Tri du tableau en ordre croissant
	    Arrays.sort(tableau);
	    System.out.println("Tableau trié : " + Arrays.toString(tableau));
	    // Recherche de la valeur la plus proche de k dans le tableau
	    int valeurProche = trouverValeurProche(tableau, k);
	    System.out.println("La valeur la plus proche de " + k + " est " + valeurProche);
	    // Affichage du maximum (dernier élément après tri)
	    System.out.println("Max : " + tableau[n - 1]);
	    // Affichage du minimum (premier élément après tri)
	    System.out.println("Min : " + tableau[0]);
	    // Demande et lecture de la valeur à insérer
	    System.out.print("Entrez la valeur à insérer : ");
	    int v = scanner.nextInt();
	    // Insertion de la valeur v en conservant l'ordre trié
	    int[] nouveauTableau = insererValeur(tableau, v);
	    System.out.println("Nouveau tableau : " + Arrays.toString(nouveauTableau));
	    // Fermeture du scanner pour libérer les ressources
	    scanner.close();
	  }
	  // Méthode pour trouver la valeur la plus proche de k dans un tableau
	  public static int trouverValeurProche(int[] tableau, int k) {
	    // Initialisation avec le premier élément du tableau
	    int valeurProche = tableau[0];
	    // Calcul de la différence initiale
	    int differenceMin = Math.abs(k - valeurProche);
	    // Parcours du tableau pour trouver la valeur avec la plus petite différence
	    for (int i = 1; i < tableau.length; i++) {
	      // Calcul de la différence absolue entre k et l'élément courant
	      int difference = Math.abs(k - tableau[i]);
	      // Si la différence est plus petite, on met à jour la valeur proche
	      if (difference < differenceMin) {
	        differenceMin = difference;
	        valeurProche = tableau[i];
	      }
	    }
	    // Retourne la valeur la plus proche trouvée
	    return valeurProche;
	  }
	  // Méthode pour insérer une valeur v dans un tableau trié
	  public static int[] insererValeur(int[] tableau, int v) {
	    // Création d'un nouveau tableau de taille +1
	    int[] nouveauTableau = new int[tableau.length + 1];
	    // Recherche de la position d'insertion
	    int i = 0;
	    // Copie des éléments inférieurs à v
	    while (i < tableau.length && tableau[i] < v) {
	      nouveauTableau[i] = tableau[i];
	      i++;
	    }
	    // Insertion de la valeur v à la position trouvée
	    nouveauTableau[i] = v;
	    // Copie des éléments restants après v
	    System.arraycopy(tableau, i, nouveauTableau, i + 1, tableau.length - i);
	    // Retourne le nouveau tableau avec la valeur insérée
	    return nouveauTableau;
	  }
	}
    

