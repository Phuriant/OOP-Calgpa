class NumberHolder {
    public int anint;
    public float aFloat;
}

public class Main {
    public static void main(String[] args) {
        NumberHolder myNumber = new NumberHolder();

        myNumber.anint = 10;
        myNumber.aFloat = 3.14f;

        System.out.println("ค่าของ anint: " + myNumber.anint);
        System.out.println("ค่าของ aFloat: " + myNumber.aFloat);
    }
}
