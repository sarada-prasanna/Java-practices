package Chain_of_responsbility_DP;

//class no-3
public class CreaditCardPayment extends PaymentHandler{

	@Override
	public void handlePayment(double amount) {
		if(amount<=1000) {
			System.out.println("paid using creadit card $="+amount);
		}else {
			next.handlePayment(amount);
		}
	}

}
