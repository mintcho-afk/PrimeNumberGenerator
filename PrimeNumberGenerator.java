
/**
    *
    Creates a new File called "PrimeNumbersUpTo1000.txt".
    Opens a new FileWriter to write onto the created file.
    Uses a loop to determine if the number is prime or not,
    if it is, it prints it and writes it to the file.
    Then it closes the FileWriter to save the prime numbers.
    *
 * @author Jack Ramos
 * @version 12/13/2024
 */
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class PrimeNumberGenerator {

    public static void main(String[] args) {
        try {
            // Create a new file named "PrimeNumbersUpTo1000.txt"
            // This is where the prime numbers up to 1000 will be stored.
            File file = new File("PrimeNumbersUpTo1000.txt");
            FileWriter fileWriter = new FileWriter(file);

            // print prime numbers from 1 - 1000 and write them to the file
            System.out.println("Prime numbers from 1 to 1000:");
            for (int i = 2; i <= 1000; i++) {
                if (isPrime(i)) {
                    System.out.println(i);
                    fileWriter.write(i + "\n");
                }
            }

            fileWriter.close();
            System.out.println("The prime numbers have been saved to 'PrimeNumbersUpTo1000.txt'");

        } catch (IOException e) {
            System.err.println("An error occurred while writing to the file.");
            e.printStackTrace();
        }
    }

    /*
     * method to check if a number is prime or not.
     */
    public static boolean isPrime(int num) {
        if (num == 2 || num == 3) {
            return true;
        }

        if (num % 2 == 0 || num % 3 == 0) {
            return false;
        }

        for (int i = 3; i * i <= num; i += 2) {
            if (num % i == 0 || num % (i + 2) == 0) {
                return false;
            }
        }

        return true;
    }
}