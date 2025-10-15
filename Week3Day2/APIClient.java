package Week3Day2;

public class APIClient {
	//SendRequest
	public void SendRequest(String endpoint) {
		System.out.println("Sending request: " + endpoint);
	}
	private void SendRequest(String endpoint, String requestbody, boolean requeststatus) {
		System.out.println("Sending request to: " + endpoint);
		System.out.println("Request Body: " + requestbody);
		if (requeststatus) {
			System.out.println("Request is Created, Status Code: 200 " + requeststatus);
		}else
			System.out.println("Internal Server Error, Status Code: 500 " + requeststatus);
	}
	public static void main(String[] args) {
		APIClient Postman = new APIClient();
		Postman.SendRequest("https://api.example.com/users", "{ \\\"username\\\": \\\"testuser\\\", \\\"password\\\": \\\"welcome@123\\\" }", false);
	}
}
