package partie3;
import java.util.Scanner;
public class Exercice9 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		        Scanner sc = new Scanner(System.in);

		        int[][] matrice = new int[3][3];
		        int somme = 0;

		        System.out.println("Entrer les elements:");

		        for(int i=0;i<3;i++){

		             for(int j=0;j<3;j++){

		                matrice[i][j] = sc.nextInt();

		                somme = somme + matrice[i][j];

		            }

		        }

		        System.out.println("La somme est: " + somme);
		    }
		}


