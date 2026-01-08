package tested.nueron19;

import javax.persistence.Column;
import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;
import javax.persistence.Id;
@Entity
@DiscriminatorValue("regularemp")

public class Regularemp extends Employee {
	@Id
	private int Slary;
	@Column
	private int bonus;
	public Regularemp()
	{
		
	}
	public Regularemp(int empid, String empname, int slary, int bonus) {
		super(empid, empname);
		Slary = slary;
		this.bonus = bonus;
	}
	public int getSlary() {
		return Slary;
	}
	public void setSlary(int slary) {
		Slary = slary;
	}
	public int getBonus() {
		return bonus;
	}
	public void setBonus(int bonus) {
		this.bonus = bonus;
	}
	@Override
	public String toString() {
		return "Regularemp [Slary=" + Slary + ", bonus=" + bonus + "]";
	}
	
	

}


