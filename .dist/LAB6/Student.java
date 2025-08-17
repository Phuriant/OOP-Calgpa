public class Student{
    String id ;
    String name;
    String addr;
    double gpa;

    Student (String id , String name){
        System.out.println("Student method 1");
    }
    Student (String id , String name, String addr){
        System.out.println("Student method 2");
    }
   
    Student (String id , String name, String addr, double gpa){
        System.out.println("Student method 3");
    }
   
   public static void main(String []args){

    Student x = new Student("001","somsri");          //Student method 1
    Student y = new Student("001","somsri","Hatyai");  //Student method 2
    Student z = new Student("001","somsri","Hatyai",3.15); //Student method 3
    //constructor ที่ตรงกับชนิดและจำนวนพารามิเตอร์ที่สุด (เรียกว่า Overload Resolution)           Ans. เเบบ Overload Resolution
   }
}

//จด 
// Overloading	การสร้างเมธอดชื่อเดียวกัน แต่ต่างกันที่ จำนวนหรือชนิดของพารามิเตอร์

// Overriding	การเขียนเมธอดใน คลาสลูก ที่มีชื่อ เหมือนกับเมธอดใน คลาสแม่ และใช้แทนกันได้เมื่อมีการสืบทอด (extends)