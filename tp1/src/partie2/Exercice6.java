package partie2;
import java.util.Scanner;
public class Exercice6 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		        Scanner sc = new Scanner(System.in);

		         int[] tab = new int[10];

		        for(int i=0;i<10;i++){

		            System.out.print("Entrer element: ");
		            tab[i] = sc.nextInt();

		        }

		        System.out.print("Entrer nombre a chercher: ");
		        int x = sc.nextInt();

		        for(int i=0;i<10;i++){

		            if(tab[i] == x){

		                System.out.println("Trouve a position: " + i);

		            }

		        }

		    }
		
}
