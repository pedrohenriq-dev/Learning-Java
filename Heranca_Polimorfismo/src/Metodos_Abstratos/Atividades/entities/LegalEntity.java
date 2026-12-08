package Metodos_Abstratos.Atividades.entities;

public class LegalEntity extends Person{
	private Integer numberEmployees;
	
	public LegalEntity() {
		super();
	}

	public LegalEntity(String name, Double anualIncome, Integer numberEmployees) {
		super(name, anualIncome);
		this.numberEmployees = numberEmployees;
	}

	public Integer getNumberEmployees() {
		return numberEmployees;
	}

	public void setNumberEmployees(Integer numberEmployees) {
		this.numberEmployees = numberEmployees;
	}
	
	
	@Override
	public double tax() {
		if(numberEmployees > 10) {
			return super.getAnualIncome() * 0.14;
		}
		else {
			return super.getAnualIncome() * 0.16;
		}
	}

}
