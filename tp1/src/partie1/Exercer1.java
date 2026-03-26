package partie1;
import java.util.Scanner;
public class Exercer1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		        Scanner sc = new Scanner(System.in);

		        System.out.print("Entrer un nombre : ");
		        int n = sc.nextInt();

		        if (n > 0) {
		            System.out.println("Le nombre est positif");
		        }
		         else if (n < 0) {
		            System.out.println("Le nombre est negatif");
		        }
		        else {
		            System.out.println("Le nombre est nul");
		        }

		    }
	
}
