package AdapterDP;

public class Main {
	public static void main(String[] args) {
		
		//using apple charger 
		AppleCharger appleCharger = new Charger();
		ApplePhone applePhone = new ApplePhone(appleCharger);
		applePhone.chargeIphone();
		
		System.out.println("----------------------------------");
		
		//using android charger
		AppleCharger appleCharger2 = new AdapterCharger(new Charger2());
		ApplePhone applePhone2 = new ApplePhone(appleCharger2);
		applePhone2.chargeIphone();
	}
}
