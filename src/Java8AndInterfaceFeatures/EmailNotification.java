package Java8AndInterfaceFeatures;

public class EmailNotification implements NotificationService {

	    @Override
	    public void sendNotification(String message) {
	        if (NotificationService.isValidMessage(message)) {
	            System.out.println("Sending Email: " + message);
	            logNotification(message); // Using default method
	        } else {
	            System.out.println("Invalid email message.");
	        }
	    }
	}
