package Week3Day2;

public class LoginTestdataSubclass extends TestDataSuperclass{
	//enterUsername() 
	//enterPassword()
	private void enterUsername(String user) {
		System.out.println("Username is: " + user);
	}
	private void enterPassword(String Password) {
		System.out.println("Password is: " + Password);
	}
	public static void main(String[] args) {
		 LoginTestdataSubclass Testdata = new  LoginTestdataSubclass();
		 Testdata.enterCredentials();
		 Testdata.navigatetoHomePage();
		 Testdata.enterUsername("Meenakshi");
		 Testdata.enterPassword("Welcome@123");
	}
}
