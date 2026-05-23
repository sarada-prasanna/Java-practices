package Chain_of_responsbility_DP;


//class no-1
public abstract class PaymentHandler {
	protected PaymentHandler next;
	public void setNext(PaymentHandler next) {
		this.next = next;
	}
	
	public abstract void handlePayment(double amount);

}
