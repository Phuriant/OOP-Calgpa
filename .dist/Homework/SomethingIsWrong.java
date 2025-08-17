public class SomethingIsWrong {
    public static void main(String[] args) {
        // สร้างอ็อบเจกต์ Rectangle ก่อนใช้งาน <-------- แก้ไขตรงนี้
        Rectangle myRect = new Rectangle();  

        myRect.width = 40;
        myRect.height = 50;

        System.out.println("myRect's area is " + myRect.area());
    }
}

// เพิ่มคลาส Rectangle นี้เพื่อให้โปรแกรมรู้จัก <------แก้ไขตรงนี้
class Rectangle {
    int width;
    int height;

    // เมธอดคำนวณพื้นที่
    int area() {
        return width * height;
    }
}
