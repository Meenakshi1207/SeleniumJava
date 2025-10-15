package Week3Day2;


//readerMode()
//fullScreenMode()
public class Safari extends Edge {
	private void ReaderMode(String text) {
		System.out.println("ReaderMode: " + text);
	}
	public void fullScreenMode(String text) {
		System.out.println("FullScreenMode: " + text);
	}
	public static void main(String[] args) {
		Safari allBrowser = new Safari();
		allBrowser.browserName("Chrome");
		allBrowser.browserVersion(12);
		allBrowser.openIncognito("Yes");
		allBrowser.clearCache("Yes");
		allBrowser.takeSnap(true);
		allBrowser.clearCookies("Yes");
		allBrowser.ReaderMode("Yes");
		allBrowser.fullScreenMode("ON");
	}
}
