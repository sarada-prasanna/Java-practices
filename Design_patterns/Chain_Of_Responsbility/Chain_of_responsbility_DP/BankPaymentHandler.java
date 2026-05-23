package Chain_of_responsbility_DP;

//class no-4
public class BankPaymentHandler extends PaymentHandler{

	@Override
	public void handlePayment(double amount) {
		if(amount<=500) {
			System.out.println("Paid using bank account $="+amount);
		}
		else {
			next.handlePayment(amount);
		}
	}

}
