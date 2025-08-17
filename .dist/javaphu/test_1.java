public class test_1{

    public String name;
    public int age;
    public int yearborn;
    public static int currentyear = 2025;


public test_1() {
        // default constructor
}

public void setname(String name){
    this.name = name;
}
public String getname(){
    return name;
}

public void setyearborn(int yearborn){
    this.yearborn = yearborn;
}
public int getyearborn(){
    return yearborn;
}

public void Calage(){
        this.age = currentyear - yearborn;
}

public int getage(){
    return age;
}

public  test_1(String name , int yearborn , int age){

    this.name =name ;
    this.yearborn =yearborn;
    this.age = age;

    System.out.println("Person 2 name : " + name);
    System.out.println("Person 2 yearborn : " + yearborn);
    System.out.println("Person 2 age : " + age);
}
public  test_1(String name , int yearborn){

    this.name =name ;
    this.yearborn =yearborn;
    this.age = currentyear - yearborn;

    System.out.println("Person 2 name : " + name);
    System.out.println("Person 2 yearborn : " + yearborn);
    System.out.println("Person 2 age : " + age);
}

public static void main(String[]args){

    //Person 1 
    test_1 p1 = new test_1();
    p1.setname("Phurinat");
    p1.setyearborn(2004);
    p1.Calage();
    System.out.println("Person 1 name : " + p1.getname());
    System.out.println("Person 1 yearborn : "+p1.getyearborn() );
    System.out.println("Person 1 age : " + p1.getage());
    System.out.println("\n");


    //Person 2 
    test_1 p2 = new test_1("Sidtisak",2005,19);
    

    //Person 3
    test_1 p3 = new test_1("Phatit",2006);


    

    


}

}