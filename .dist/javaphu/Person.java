class Person{
   public String name;          //Attribute (คุณสมบัติ) ชื่อ
   public int age ;                                   //อายุ
   public double height;
   public double weight;        

public Person(){
    // อาจจะเว้นว่างไว้ หรือกำหนดค่าเริ่มต้น
}     

public Person(String name, int age, double height, double weight){
    this.name=name;
    this.age=age;
    this.height=height;
    this.weight=weight;
}                

public void setname(String name){   //Setter Method  จะใช้ void เนื่องจากจะไม่คืนค่าเเล้ว  //ภายในวงเล็บ (String name) คือ ตัวเเปรที่ถูกส่งเข้ามา
    this.name = name ;                  //this.name คือตัวเเปรของ method ที่กำลังทำงานอยู่ ซึ่งจากบรรทัดนี้ไห้ this.name = ค่า name ที่ส่งเข้ามายัง method นี้
}

public String getname(){           //getter Method คือการดึงค่าจากตัวเเปร จะไม่ใช้ void เนื่องจากต้องการคืนค่า เราต้องการจะใช้ return ค่า
    return name;                   //ส่งค่าตัวเเปรออกไป
}

public void setage(int age){
    this.age = age;

}
public int getage(){
    return age ; 
}

public void setheight(double height){
    this.height = height;

}

public double getheight(){
    return height;
}

public void setweight(double weight){
    this.weight = weight;

}

public double getweight(){
    return weight;
}


public void sayHello(String name){        //     รับค่า name มาจาก ที่เรียกใช้
     System.out.println("THis is a method sayHello 1 : "+ name ) ;  //สั่งปริ้น name ตัวนั้น           

}   
 public void sayHello(String"This i name, int age) {
        System.out.println(s a method sayHello 2 Overloading : " + name + age + "year old");
    }

public double CalBMI(){
     return this.weight / (this.height/100 * this.height/100);
   
}


public static void main (String []args){        //จุดเริ่มต้นของโปรเเกรม
    Person p1 = new Person();                   //สร้าง object
    p1.setname("Phurinat");                    //ใช้ setter เพื่อ setname
    p1.setage(20);                              //ใช้ setter เพ่อ setage 
    p1.setheight(170);    
    p1.setweight(50);             

    System.out.println("Name : " + p1.getname());       //ปริ้นออกมาเเละ ดึง getname
    System.out.println("age  : " + p1.getage());        //ปริ้นออกมาเเละ ดึง getage
    System.out.println("Height  : " + p1.getheight());        
    System.out.println("Weight : " + p1.getweight());  
    System.out.printf("BMI : %.2f\n",p1.CalBMI());      
    p1.sayHello("Phu");

    Person p2 = new Person();  //Overloading test
    p2.sayHello("MEEN,2004");


    Person p3 = new Person("MOS",26,180,60);  // Conducture
    System.out.println("Name : " + p3.getname()); 
    
   

}    


}