package Week2Day1;

public class Browser {
	private Browser EdgeBrowser;

	public String launchBrowser(String browserName) {
		System.out.println("Browser launched Successfully");
		return browserName;
	}

	public void loadUrl() {
		System.out.println("Application URL Loaded Successfully");
	}

	public static void main(String[] args) {
		Browser Browser = new Browser();
		String name = Browser.launchBrowser("Chrome");
		System.out.println("Returned Browser:" + name);
		Browser.loadUrl();
		
		Browser.EdgeBrowser = new Browser();
		String name1 = Browser.launchBrowser("Edge");
        System.out.println("Returned Browser: " + name1);
        Browser.loadUrl();
	}

}
