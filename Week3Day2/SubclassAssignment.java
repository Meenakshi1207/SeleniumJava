package Week3Day2;

public class SubclassAssignment extends SuperclassAssignment {

	public void Network(String msg, Boolean snap) {
		System.out.println("The Network speed : " + msg);
		System.out.println("Status : " + snap);

	}
	public static void main(String[] args) {
		SubclassAssignment Social = new SubclassAssignment();
		Social.Network("High", true);
	}

}
