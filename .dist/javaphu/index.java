public class index{

    public String Name ;
    public int age;
    public String id;
    public int yearborn;

    public index(){
        
    }
    public index(String Name, String id, int age) {
    this.Name = Name;
    this.id = id;
    this.age = age;
    this.yearborn = 2025 - age; // คำนวณปีเกิดอัตโนมัติ
}

    public index (String Name, String id , int age,int yearborn){
        this.Name = Name;
        this.id = id;
        this.age =age;
        setage(age);

    }

 public String getName(){
    return Name;
 }
 public void setName(String Name){
    this.Name = Name;
 }

 public String getid(){
    return id;
 }
 public void setid(String id){
    this.id = id;
 }

 public int getage(){
    return age;
 }
 public void setage(int age){
    this.age=age;
     this.yearborn = 2025 - age;
 }

 public int getyearborn(){
    return yearborn;
 }


}