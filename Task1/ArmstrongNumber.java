import java.util.Scanner;

public class ArmstrongNumber {

    // Method to check whether a number is Armstrong or not
    public static boolean isArmstrong(int number) {

        // Negative numbers are not Armstrong numbers
        if (number < 0) {
            return false;
        }

        int originalNumber = number;
        int digits = String.valueOf(number).length();
        int sum = 0;

        while (number > 0) {
            int digit = number % 10;
            sum += (int) Math.pow(digit, digits);
            number = number / 10;
        }

        return sum == originalNumber;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");

        // Input validation
        if (!sc.hasNextInt()) {
            System.out.println("Invalid input! Please enter a whole number.");
            sc.close();
            return;
        }

        int number = sc.nextInt();

        if (isArmstrong(number)) {
            System.out.println(number + " is an Armstrong Number.");
        } else {
            System.out.println(number + " is not an Armstrong Number.");
        }

        sc.close();
    }
}