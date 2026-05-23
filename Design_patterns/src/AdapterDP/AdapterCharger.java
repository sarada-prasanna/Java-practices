package AdapterDP;

public class AdapterCharger implements AppleCharger{

	private AndroidCharger androidCharger;
	
	public AdapterCharger(AndroidCharger androidCharger) {
		super();
		this.androidCharger = androidCharger;
	}

	@Override
	public void chargeIPhone() {
		// TODO Auto-generated method stub
		androidCharger.chargerAndroidPhone();
		System.out.println("Your phone is charging with adapter");
	}

}
