import java.io.*;

class READ2 {
    public static void main(String args[]) throws IOException {
        BufferedReader stdin = new BufferedReader(new InputStreamReader(System.in));
        String Input = "";
        
        System.out.println("Enter any input");
        Input = stdin.readLine();
        System.out.println("Your input is " + Input);
    }
}
