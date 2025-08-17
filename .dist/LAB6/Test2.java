public class Test2{
    public static void main(String []args){
        float t = 100f; // t = 100
        System.out.println("Before Passing Arguments : t = "+ t);
        F2C(t);     // ส่งค่า t เข้าไป
        System.out.println("After Passing Arguments : t = "+ t);    // t จะยังเป็น 100
    }
    public static void F2C(float t){ // ส่งค่า float  primitive type
        t = t * 5 / 9;  // เปลี่ยนค่า t
        System.out.println("In ChangThem : t = " + t);

    }
}
class tObject{
    public float t =10f;
}

//ANS  -------> ค่าตัวเลขแบบ float ซึ่งเป็น primitive type
// เปลี่ยนค่าภายในเมธอดได้แค่ชั่วคราว ไม่กระทบตัวแปรจริงใน main
//  เพราะเป็นการเปลี่ยนค่าของตัวสำเนา ไม่ใช่ตัวจริง
// primitive type (เช่น float, int) → จะส่ง สำเนาค่า