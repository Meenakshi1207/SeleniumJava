package Week3Day3;

public abstract class CanaraBank implements Payments{

	@Override
	public void cashOnDelivery() {
		System.out.println("Cash On Delivery : 10000");
	}

	@Override
	public void upiPayments() {
		System.out.println("UPI Payment done Successfully : 10000");
	}

	@Override
	public void cardPayments(String text) {
		System.out.println("Card Payments is Available");
	}

	@Override
	public void internetBanking() {
		System.out.println("Site displayed for Internet Banking");
	}
	public void recordPaymentDetails() {
		System.out.println("Recorded Payment details");
	}
	
}
