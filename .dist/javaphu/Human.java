//โปรเเกรมคำนวน อายุจาก ปีเกิด โดยเอา ปีปัจจุบัน-ปีเกิด
public class Human{
    //กำหนด เเอททรีบิ๋ว
    public String Name;  //ชื่อเป็น String
    public int age;      //อายุเป็น int 
    public int yearborn; // ปีเกิดเป็น int
    public int currentYear;

    

public String getName(){
        return Name;
}
public void setName(String Name){
    this.Name=Name;
}

public int getyearborn(){
        return yearborn;
}
public void setyearborn(int yearborn){
        this.yearborn = yearborn;
}

public void setcurrentYear(int currentYear){
        this.currentYear = currentYear;
}
public int Calage(){
        this.age = currentYear - yearborn;
        return age;
}



public static void main(String []args){
//ส่วน main เริ่มทำงานของโปรเเกรม
        Human h1 = new Human();
        h1.Name = "Phurinat";
        h1.currentYear=2025;
        h1.yearborn = 2004;
        h1.Calage();

        System.out.println("Name : " + h1.Name);
        System.out.println("yearborn : " + h1.yearborn );
        System.out.println("age : " + h1.age );
}
}