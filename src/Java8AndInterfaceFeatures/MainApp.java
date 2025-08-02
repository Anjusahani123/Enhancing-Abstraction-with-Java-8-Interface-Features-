package Java8AndInterfaceFeatures;

public class MainApp {
	    public static void main(String[] args) {
	        NotificationService emailService = new EmailNotification();
	        NotificationService smsService = new SMSNotification();

	        emailService.sendNotification("Your OTP is 123456");
	        smsService.sendNotification("Welcome to SMS Alert System!");

	        // Calling static method directly from interface
	        System.out.println("Is empty valid? " + NotificationService.isValidMessage(""));
	    }
	}
