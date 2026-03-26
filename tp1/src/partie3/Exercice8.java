package partie3;
import java.util.Scanner;

public class Exercice8 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		

		        Scanner sc = new Scanner(System.in);

		        int[][] matrice = new int[3][3];

		        System.out.println("Entrer les elements de la matrice:");

		        for(int i=0;i<3;i++){

		            for(int j=0;j<3;j++){

 		                matrice[i][j] = sc.nextInt();

		            }

		        }

		        System.out.println("La matrice est:");

		        for(int i=0;i<3;i++){

		            for(int j=0;j<3;j++){

		                System.out.print(matrice[i][j] + " ");

		            }

		            System.out.println();

		        }
		    }
		}

	
