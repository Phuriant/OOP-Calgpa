import java.io.*;

class Read1 {
    public static void main(String args[]) throws IOException {
        char c;

        System.out.println("Enter one character: ");
        c = (char) System.in.read();
        System.out.println("Your data is " + c);
    }
}