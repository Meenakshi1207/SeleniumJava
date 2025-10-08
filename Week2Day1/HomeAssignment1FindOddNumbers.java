package Week2Day1;

public class HomeAssignment1FindOddNumbers {
	public static void main(String[] args) {
		// Find ODD Numbers
		int maxRange = 11;
		for (int i = 1; i <= maxRange; i++)
			if (i % 2 != 0) {
				System.out.println(i + "");
			}
		// Find Even Numbers
		int maxRangeeven = 35;
		for (int i = 1; i <= maxRangeeven; i++)
			if (i % 2 == 0) {
				System.out.println(i + "");
			}

	}

}
