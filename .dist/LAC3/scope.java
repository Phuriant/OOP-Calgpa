public class scope {
    public static void main(String[] args) {
        {
            int x = 12;
            {
                int q = 96;
                System.out.println(q); // int q จะปริ้นได้เเค่ในบล็อคนี้
            }
        }
    }
}
