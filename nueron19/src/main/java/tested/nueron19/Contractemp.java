package tested.nueron19;

import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;

@Entity
@DiscriminatorValue("Contractemp")

public class Contractemp extends Employee{
	private float pay_per_hour;
     public Contractemp()
     {
    	 
     }
	public Contractemp(float pay_per_hour) {
		super();
		this.pay_per_hour = pay_per_hour;
	}

	public float getPay_per_hour() {
		return pay_per_hour;
	}

	public void setPay_per_hour(float pay_per_hour) {
		this.pay_per_hour = pay_per_hour;
	}

	@Override
	public String toString() {
		return "Contractemp [pay_per_hour=" + pay_per_hour + "]";
	}

}
