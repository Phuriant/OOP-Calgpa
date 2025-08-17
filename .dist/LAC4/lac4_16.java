public class lac4_16 {
    public static void main(String[] args) {
        Integer n1 = new Integer(47);
        Integer n2 = new Integer(47);
        System.out.println(n1 == n2);  // เปรียบเทียบที่อยู่ของ object (false)
        System.out.println(n1 != n2);  // true เพราะเป็น object คนละตัว
    }
}
