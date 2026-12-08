package Metodos_Abstratos.Atividades.application;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

import Metodos_Abstratos.Atividades.entities.Individual;
import Metodos_Abstratos.Atividades.entities.LegalEntity;
import Metodos_Abstratos.Atividades.entities.Person;

public class Program {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of tax payers: ");
        int n = sc.nextInt();
        
        Person[] personVect = new Person[n];
        
        for(int i = 0; i < personVect.length; i++) {
        	System.out.println("Tax payer #" + (i + 1) + " data:");
        	
        	System.out.print("Individual or company (i/c)? ");
        	char verification = sc.next().charAt(0);
        	sc.nextLine();
        	
        	System.out.print("Name: ");
        	String name = sc.nextLine();
        	
        	System.out.print("Anual income: ");
        	double anualIncome = sc.nextDouble();
        	
        	if(verification == 'i' || verification == 'I') {
        		System.out.print("Health expenditures: ");
        		double healthExpenses = sc.nextDouble();
        		
        		personVect[i] = new Individual(name, anualIncome, healthExpenses);
        		
        	}
        	else if(verification == 'c' || verification == 'C') {
        		System.out.print("Number of employees: ");
        		int numberEmployees = sc.nextInt();
        		
        		personVect[i] = new LegalEntity(name, anualIncome, numberEmployees);
        	}
        	else {
        		System.out.println("Enter only the letters i or c!");
        	}
        	
        }
        
        System.out.println("TAXES PAID: ");
        double sum = 0;
        
        for(int i = 0; i < personVect.length; i++) {
        	System.out.printf("%s: R$ %.2f%n", personVect[i].getName(), personVect[i].tax());
        	sum += personVect[i].tax();
        }
        
        System.out.println();
        
        System.out.printf("TOTAL TAXES: R$ %.2f", sum);

        sc.close();
    }
}
