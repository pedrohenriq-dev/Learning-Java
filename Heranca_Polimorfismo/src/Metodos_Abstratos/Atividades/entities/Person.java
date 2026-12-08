package Metodos_Abstratos.Atividades.entities;

public abstract class Person {
	private String name;
	private Double anualIncome;
	
	public Person() {
		
	}
	
	public Person(String name, Double anualIncome) {
		this.name = name;
		this.anualIncome = anualIncome;
	}
	
	public String getName() {
		return name;
	}

	public Double getAnualIncome() {
		return anualIncome;
	}
	
	public void setName(String name) {
		this.name = name;
	}

	public void setAnualIncome(Double anualIncome) {
		this.anualIncome = anualIncome;
	}

	public abstract double tax();
}
