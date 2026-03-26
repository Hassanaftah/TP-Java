package partie2;
import java.util.Scanner;
public class Exercice7 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		        Scanner sc = new Scanner(System.in);

		        System.out.print("Entrer taille tableau: ");
		        int n = sc.nextInt();

		        int[] tab = new int[n];

		        for(int i=0;i<n;i++){

		             System.out.print("Entrer element: ");
		            tab[i] = sc.nextInt();

		        }

		        int max = tab[0];

		        for(int i=1;i<n;i++){

		            if(tab[i] > max){

		                max = tab[i];

		            }

		        }

		        System.out.println("Le maximum est: " + max);
		    }
		
}
