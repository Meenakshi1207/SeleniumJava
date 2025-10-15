package Week3Day2;

public class TextfieldSubclass extends WebElementBaseclass {
	//gettext
	public void gettext() {
		String text = "Inheritance";
		System.out.println("Title" + text);
	}
	public static void main(String[] args) {
		TextfieldSubclass text = new TextfieldSubclass();
		text.gettext();
	}

}
