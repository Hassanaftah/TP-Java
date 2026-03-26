package partie2;
import java.util.Scanner;
public class Exercice5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		        Scanner sc = new Scanner(System.in);

		        System.out.print("Entrer la taille du tableau: ");
		        int n = sc.nextInt();

		         int[] tab = new int[n];

		        for(int i=0; i<n; i++){

		            System.out.print("Entrer element "+i+" : ");
		            tab[i] = sc.nextInt();

		        }

		        System.out.println("Les elements du tableau:");

		        for(int i=0; i<n; i++){

		            System.out.println(tab[i]);

		        }

		    }
		}


