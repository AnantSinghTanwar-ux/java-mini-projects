import java.util.Scanner;

public class PomodoroTimer {
    public static void main(String[] args) throws InterruptedException {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter focus time (minutes): ");
        int minutes = sc.nextInt();
        sc.close();

        int seconds = minutes * 60;
        System.out.println("\nFocus session started for " + minutes + " minutes 🧠");
        while (seconds > 0) {
            System.out.print("\rTime left: " + seconds + "s   ");
            Thread.sleep(1000);
            seconds--;
        }
        System.out.println("\n\n⏰ Time's up! Take a short break ☕");
    }
}
