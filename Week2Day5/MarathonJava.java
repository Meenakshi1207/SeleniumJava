package Week2Day5;

public class MarathonJava {
	public static void main(String[] args) {
		String s = "Hello World";
		String arr[] = s.split(" ");
		System.out.println("Length of the last word: "+arr[1].length());
		
		String s1 = "fly me to the moon";
		String arr1[] = s1.split(" ");
		System.out.println("Length of the last word: "+arr1[arr1.length-1].length());
		
		
		String s2 = "luffy is still joyboy";
		String arr2[] = s2.split(" ");
		System.out.println("Length of the last word: "+arr2[arr2.length-1].length());
	}

}
