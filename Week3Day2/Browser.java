package Week3Day2;

public class Browser {
	
	//browserName
	//browserVersion
	
	public static void browserName(String name) {
		System.out.println("BrowserName: " + name);
	}
	public void browserVersion(int version) {
		System.out.println("Version No: " + version);
	}
	public static void main(String[] args) {
		Browser obj = new Browser();
		obj.browserName("Chrome");
		obj.browserVersion(12);
	}

}
