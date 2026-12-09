package application;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Program {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		try {
			String[] stringVect = sc.nextLine().split(" ");
			
			int position = sc.nextInt();
			
			System.out.println("Vetor na posição que foi informado: " + stringVect[position]);
		}
		catch(ArrayIndexOutOfBoundsException e) {
			System.out.println("Invalid Position!");
		}
		catch(InputMismatchException e) {
			System.out.println("Input Error!");
		}
		
		System.out.println("End of Program!");
		
		
		sc.close();
	}

}
