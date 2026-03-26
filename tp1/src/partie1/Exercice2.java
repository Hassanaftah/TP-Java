package partie1;
import java.util.Scanner;

public class Exercice2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		

		        Scanner sc = new Scanner(System.in);

		        int a, b, c;

		        System.out.print("Entrer le premier nombre: ");
		        a = sc.nextInt();

		        System.out.print("Entrer le deuxieme nombre: ");
		        b = sc.nextInt();

		         System.out.print("Entrer le troisieme nombre: ");
		        c = sc.nextInt();

		        int max = a;

		        if (b > max) {
		            max = b;
		        }

		        if (c > max) {
		            max = c;
		        }

		        System.out.println("Le plus grand est: " + max);
		    }
		}

	
