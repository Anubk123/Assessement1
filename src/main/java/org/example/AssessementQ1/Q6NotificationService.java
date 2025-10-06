package org.example.AssessementQ1;


    // Product Interface
    interface Notification {
        void notifyUser();
    }

    // Concrete Product 1
    class EmailNotification implements Notification {
        @Override
        public void notifyUser() {
            System.out.println("Sending an Email Notification");
        }
    }

    // Concrete Product 2
    class SMSNotification implements Notification {
        @Override
        public void notifyUser() {
            System.out.println("Sending an SMS Notification");
        }
    }

    // Concrete Product 3
    class PushNotification implements Notification {
        @Override
        public void notifyUser() {
            System.out.println("Sending a Push Notification");
        }
    }

    // Factory Class
    class NotificationFactory {
        public Notification createNotification(String type) {
            if (type == null || type.isEmpty()) return null;

            switch (type.toLowerCase()) {
                case "email":
                    return new EmailNotification();
                case "sms":
                    return new SMSNotification();
                case "push":
                    return new PushNotification();
                default:
                    System.out.println("Unknown notification type: " + type);
                    return null;
            }
        }
    }

    // Main class to test the Factory
    public class Q6NotificationService {
        public static void main(String[] args) {
            NotificationFactory factory = new NotificationFactory();

            // Test with different types
            Notification email = factory.createNotification("email");
            Notification sms = factory.createNotification("sms");
            Notification push = factory.createNotification("push");
            Notification unknown = factory.createNotification("fax");

            if (email != null) email.notifyUser();
            if (sms != null) sms.notifyUser();
            if (push != null) push.notifyUser();
            if (unknown != null) unknown.notifyUser(); // Will not run
        }
    }


