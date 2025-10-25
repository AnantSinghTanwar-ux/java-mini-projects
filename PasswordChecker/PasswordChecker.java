import java.util.Scanner;

public class PasswordChecker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a password: ");
        String password = sc.nextLine();
        sc.close();

        int score = 0;
        if (password.length() >= 8) score++;
        if (password.matches(".*[A-Z].*")) score++;
        if (password.matches(".*[a-z].*")) score++;
        if (password.matches(".*\\d.*")) score++;
        if (password.matches(".*[!@#$%^&*()].*")) score++;

        System.out.println("\nPassword strength: " + strengthLabel(score));
    }

    private static String strengthLabel(int score) {
        switch (score) {
            case 5: return "Excellent 💪";
            case 4: return "Strong 👍";
            case 3: return "Moderate 😐";
            case 2: return "Weak 😬";
            default: return "Very Weak ❌";
        }
    }
}
