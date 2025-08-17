import java.lang.*; 
class Lab4_4
{
    public static void main(String[] args)
    {
        int x, y, z = 5;                        // z = 5, x และ y ยังไม่ได้กำหนดค่า
        System.out.println("z=" + z);         

        z *= 2;                          // z= z * 2 → z = 10
        System.out.println("z=" + z);          

        x = y = z + 5;                          // z =10 → x =y =15
        System.out.println("x=" + x + ",y=" + y + ",z=" + z);  

        y += ++y + x++ + (z--) + 5;
        /*
            ++y     = 16  เพิ่มก่อนใช้
            x++     = 15 (ใช้ก่อนเพิ่ม → x จะกลายเป็น 16 หลังบรรทัดนี้)
            z--     = 10 (ใช้ก่อนลด → z จะกลายเป็น 9 หลังบรรทัดนี้)
         
            y += 16 + 15 + 10 + 5 = 46
            y = 15 + 46 = 61
        */

        System.out.println("x=" + x + ",y=" + y + ",z=" + z); 
    }
}
