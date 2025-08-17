class dataclass {
    int i;
    float f;
    boolean b;
}

public class data {
    public static void main(String[] args) {
        DataOnly data = new DataOnly();

        data.i = 10;
        data.f = 3.14f;
        data.b = true;

        System.out.println("i = " + data.i);
        System.out.println("f = " + data.f);
        System.out.println("b = " + data.b);
    }
}
