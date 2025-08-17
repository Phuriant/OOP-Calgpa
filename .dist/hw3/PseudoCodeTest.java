public class PseudoCodeTest {
    public static void main(String[] args) {
        testBlock1(10, 15);
        testBlock1(0, 15);

        testBlock2(10, 15);
        testBlock2(0, 15);

        testBlock3(10, 15);
        testBlock3(0, 15);
    }

    static void testBlock1(int x, int y) {
        System.out.println("Block 1 - Input x=" + x + ", y=" + y);
        if (x == 0) {
            System.out.println("BYE");
            return;
        } else {
            x = x - 1;
        }
        System.out.println("X = " + x);
        System.out.println();
    }

    static void testBlock2(int x, int y) {
        System.out.println("Block 2 - Input x=" + x + ", y=" + y);
        if (x == 0) {
            y = y + 1;
            x = y;
        }
        System.out.println("X = " + x);
        System.out.println("Y = " + y);
        System.out.println();
    }

    static void testBlock3(int x, int y) {
        System.out.println("Block 3 - Input x=" + x + ", y=" + y);
        if (x != 0 && y > 10) {
            x = x + y;
        } else {
            y = x * y;
        }
        System.out.println("X = " + x);
        System.out.println("Y = " + y);
        System.out.println();
    }
}
