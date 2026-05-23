package AdapterDP;

public class ApplePhone {
	private AppleCharger appleCharger;
	
	public ApplePhone(AppleCharger appleCharger) {
		super();
		this.appleCharger = appleCharger;
	}

	public void chargeIphone() {
		appleCharger.chargeIPhone();
	}
}
