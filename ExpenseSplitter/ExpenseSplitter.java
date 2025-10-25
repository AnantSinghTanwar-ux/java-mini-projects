import java.util.Scanner;

public class ExpenseSplitter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter total bill amount: ");
        double total = sc.nextDouble();
        System.out.print("Enter number of people: ");
        int people = sc.nextInt();
        sc.close();

        double perPerson = Math.round((total / people) * 100.0) / 100.0;
        double remainder = Math.round((total - (perPerson * people)) * 100.0) / 100.0;

        System.out.println("\nEach person owes: $" + perPerson);
        if (remainder != 0)
            System.out.println("⚠️ Note: There's a $" + remainder + " rounding difference.");
    }
}
