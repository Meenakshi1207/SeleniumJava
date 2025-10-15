package Week3Day2;

public class MultipleOverloadAssignment {
	
	//reportStep
	
	public void reportStep(String msg, String status) {
		System.out.println(msg + " " + status);
	}
	public void reportStep(String msg, Boolean snap) {
		System.out.println(msg + " " + snap);
	}
	public static void main(String[] args) {
		MultipleOverloadAssignment call = new MultipleOverloadAssignment();
		call.reportStep("Welcome", "testLeaf");
	}
}
