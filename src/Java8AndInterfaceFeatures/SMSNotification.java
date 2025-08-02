package Java8AndInterfaceFeatures;


	
	public class SMSNotification implements NotificationService {

	    @Override
	    public void sendNotification(String message) {
	        if (NotificationService.isValidMessage(message)) {
	            System.out.println("Sending SMS: " + message);
	            logNotification(message); // Using default method
	        } else {
	            System.out.println("Invalid SMS message.");
	        }
	    }

	    // Optionally override the default method
	    @Override
	    public void logNotification(String message) {
	        System.out.println("SMS Log >> " + message);
	    }
	}
