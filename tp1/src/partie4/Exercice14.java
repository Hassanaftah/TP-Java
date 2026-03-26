package partie4;
import java.util.Scanner;
public class Exercice14 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	

		        Scanner sc = new Scanner(System.in);

		        System.out.print("Entrer une chaine: ");
		        String s = sc.nextLine();

		        String inv = "";

		        for(int i=s.length()-1;i>=0;i--){

		            inv = inv + s.charAt(i);

		        }

		        if(s.equals(inv)){

		             System.out.println("Palindrome");

		        }
		        else{

		            System.out.println("Pas palindrome");

		        }

		    }
		}

	
