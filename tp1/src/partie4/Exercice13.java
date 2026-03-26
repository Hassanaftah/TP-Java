package partie4;
import java.util.Scanner;
public class Exercice13 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		        Scanner sc = new Scanner(System.in);

		        System.out.print("Entrer une chaine: ");
		        String s = sc.nextLine();

		        String inverse = "";
 
		        for(int i=s.length()-1;i>=0;i--){

		            inverse = inverse + s.charAt(i);

		        }

		        System.out.println("Inverse: " + inverse);
		    }
		}

	
