package Week3Day3;

public class Amazon extends CanaraBank {
	public static void main(String[] args) {
		Amazon bank = new Amazon();
		bank.cashOnDelivery();
		bank.upiPayments();
		bank.cardPayments("Success");
		bank.internetBanking();
		bank.recordPaymentDetails();
		
	}

	@Override
	public void cardPayments() {
		System.out.println("card Payments done Successfully");
	}
	
}
