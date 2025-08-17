public class hw2_2
 {
    public static int x = 7;  // class variable (ใช้ร่วมกัน)
    public int y = 3;         // instance variable (ของใครของมัน)

    public static void main(String[] args) {
        IdentifyMyParts a = new IdentifyMyParts();  
        IdentifyMyParts b = new IdentifyMyParts();  

        a.y = 5;  // เปลี่ยน y ของ a
        b.y = 6;  // เปลี่ยน y ของ b

        IdentifyMyParts.x = 1;  

        a.x = 1;  
        b.x = a.x + 2; 

        // แสดงผลลัพธ์
        System.out.println("a.y = " + a.y);
        System.out.println("b.y = " + b.y);
        System.out.println("IdentifyMyParts.x = " + IdentifyMyParts.x);
        System.out.println("a.x = " + a.x);
        System.out.println("b.x = " + b.x);
    }
}
