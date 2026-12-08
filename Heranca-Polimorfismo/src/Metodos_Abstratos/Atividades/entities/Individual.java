package Metodos_Abstratos.Atividades.entities;

public class Individual extends Person{
	private Double healthExpenses;
	
	public Individual() {
		super();
	}

	public Individual(String name, Double anualIncome) {
		super(name, anualIncome);
	}
	
	public Individual(String name, Double anualIncome, Double healthExpenses) {
		super(name, anualIncome);
		this.healthExpenses = healthExpenses;
	}

	public double getHealthExpenses() {
		return healthExpenses;
	}

	public void setHealthExpenses(double healthExpenses) {
		this.healthExpenses = healthExpenses;
	}
	
	@Override
	public double tax() {
		if(super.getAnualIncome() < 20000.00) {
			return (super.getAnualIncome() * 0.15) - (healthExpenses * 0.5);
		}
		else {
			return (super.getAnualIncome() * 0.25) - (healthExpenses * 0.5);
		}
	}
}
