package Chain_of_responsbility_DP;

public class ChainOfResponsbilityApp {
	public static void main(String[] args) {
		PaymentHandler bank = new BankPaymentHandler();
		PaymentHandler creditCard = new CreaditCardPayment();
		PaymentHandler paypal = new PayPalPaymentHandler();
		
		bank.setNext(creditCard);
		creditCard.setNext(paypal);
		
		bank.handlePayment(600);
		bank.handlePayment(200);
		bank.handlePayment(1200);
		bank.handlePayment(600);
			
		
	}

}
