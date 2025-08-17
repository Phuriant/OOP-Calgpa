public class Student_7 extends People{
    double grade;
    int age;

    public Student_7(){
        this.grade =2.56;
        this.age = 17;
        //  มี default constructor คือ  Student_7
    }

    public void printData(){
        System.out.println("Age : " + this.age);
        System.out.println("Grade : " + this.grade);
        
    }

    public static void main (String [] args){
        Student_7 s1 = new Student_7();    
        s1.name = "Kasikrit";
        System.out.println ("Name : " + s1.name);
        s1.printData();
    }
}