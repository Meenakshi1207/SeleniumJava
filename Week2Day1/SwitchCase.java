package Week2Day1;

public class SwitchCase {
	public static void main(String[] args) {
		String browsername = "Chrome";
		
		switch(browsername) {
		case "Chrome":
			System.out.println("The current script is executing in Chrome");
		case "Edge":
			System.out.println("The current script is executing in Edge");
		case "Firefox":
			System.out.println("The current script is executing in Firefox");
		default:
			System.out.println("Please Enter the valid browsername");
			break;
		}
	}

}
