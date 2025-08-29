import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        // create an array to store 5 numbers
        int[] numbers = new int[5];

        // create the Scanner object to read user input
        Scanner scanner = new Scanner(System.in);

        // loop to read 5 numbers from the user and store them in the array
        for (int i = 0; i < 5; i++) {
            System.out.println("Enter number " + (i + 1) + ":");
            numbers[i] = scanner.nextInt();
        }

        // initialize maxValue with the first element and update it if a larger number is found
        int maxValue = numbers[0];
        for (int i = 0; i < 5; i++) {
            maxValue = numbers[i] > maxValue ? numbers[i] : maxValue;
        }

        // print the largest number in the list
        System.out.println("The largest number in the list is: " + maxValue);

        scanner.close(); // always good practice to close the scanner
    }
}