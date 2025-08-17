import java.io.IOException;
import java.util.Scanner;

public class READ3 {
    public static void main(String args[]) throws IOException {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter some input:");
        String input = scanner.nextLine();

        System.out.println("Your input is: " + input);

        scanner.close();
    }
}
