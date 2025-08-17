public class Test3{
    public static void main(String []args){
        tObject o = new tObject();
        o.t =100f;
        System.out.println("Before Passing Arguments : t = "+ o.t);
        F2C(o);
        System.out.println("After Passing Arguments : t = "+ o.t);
    }
    public static void F2C(tObject o){
        o.t = o.t *5/9;
        System.out.println("In ChangThem : t = " + o.t);

    }
}
class tObject{
    public float t =10f;
}

// AWS Test3 เราส่ง อ็อบเจ็กต์ (object) ซึ่งเป็น reference type
// ถ้าเป็น object → จะส่ง สำเนาของตัวชี้ (reference) ไปยัง object เดิม
// Test3: เปลี่ยนค่าข้างใน object แล้วมีผลจริงนอกเมธอด
//  เพราะแม้จะส่งสำเนา reference ไป แต่ reference นั้นชี้ไปยัง object เดียวกันกับใน main