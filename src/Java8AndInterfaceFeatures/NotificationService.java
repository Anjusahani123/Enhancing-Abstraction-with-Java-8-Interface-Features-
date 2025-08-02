package Java8AndInterfaceFeatures;


	
	public interface NotificationService {
	    
	    void sendNotification(String message);

	    // Default method (shared logging behavior)
	    default void logNotification(String message) {
	        System.out.println("Logging notification: " + message);
	    }

	    // Static utility method (message validation)
	    static boolean isValidMessage(String message) {
	        return message != null && !message.trim().isEmpty();
	    }
	}