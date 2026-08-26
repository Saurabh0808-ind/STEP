package basic.assigment_problems;

public class LoginAttempt {

    static void simulateLogin(String correctCode, String[] attempts) {

        boolean accessGranted = false;

        for (int i = 0; i < attempts.length; i++) {

            if (correctCode.equals(attempts[i])) {
                System.out.println("Access granted on attempt " + (i + 1));
                accessGranted = true;
                break;
            }
        }

        if (!accessGranted) {
            System.out.println("Access denied — all attempts used");
        }
    }

    public static void main(String[] args) {

        String correctCode = "1234";

        String[] attempts = {"0000", "1234", "9999"};

        simulateLogin(correctCode, attempts);
    }
}