package partie3;
import java.util.Scanner;
public class Exercice10 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		

		        Scanner sc = new Scanner(System.in);

		        int[][] m = new int[3][3];

		        System.out.println("Entrer matrice:");

		        for(int i=0;i<3;i++){

		             for(int j=0;j<3;j++){

		                m[i][j] = sc.nextInt();

		            }

		        }

		        System.out.println("Transpose:");

		        for(int i=0;i<3;i++){

		            for(int j=0;j<3;j++){

		                System.out.print(m[j][i] + " ");

		            }

		            System.out.println();
		        }
		    }
		}


