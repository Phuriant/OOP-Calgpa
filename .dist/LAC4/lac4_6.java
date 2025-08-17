public class lac4_6 {
    public static void main(String[] args) {
        double r = 0;
        while (r < 0.99d) {
            r = Math.random();          // สุ่มเลข double ระหว่าง 0.0 ถึง 1.0 (ไม่รวม 1.0)
            System.out.println(r);     // แสดงค่าที่สุ่มได้ในแต่ละรอบ
        }
    }
}
