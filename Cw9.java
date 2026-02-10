public class Cw9 {
    public static void main(String[] args) {
        String email = "test@gmail.com";
        boolean isValid = true;

        
        if (email.contains(" ")) {
            isValid = false;
        }
        
        
        int firstAt = email.indexOf("@");
        int lastAt = email.lastIndexOf("@");
        if (firstAt == -1 || firstAt != lastAt) {
            isValid = false;
        }

        
        if (firstAt < 1) {
            isValid = false;
        }

        
        if (!email.contains(".")) {
            isValid = false;
        }

        
        if (isValid) {
            System.out.println("Valid");
        } else {
            System.out.println("Invalid");
        }
    }
}