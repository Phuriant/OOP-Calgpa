public class Phu{

    public static void main (String args[]){

        

        index p1 = new index();
        p1.Name = "Phurinat";
        p1.id = "6610210720";
        p1.setage (20);
       

        
        index p2 = new index();
        p2.Name = "Phathit";
        p2.id = "6610210699";
        p2.setage (21);
        

        index p3 = new index("Ronnarat","6611110368",23);

        System.out.println("Name: " + p3.Name);
        System.out.println("StudentId: " + p3.id);
        System.out.println("Age: " + p3.age +"\n");


        System.out.println("Name :" + p1.Name);
        System.out.println("StudentId:" + p1.id);
        System.out.println("Age :" + p1.age+"\n");
        System.out.println("Yearborn: " + p1.getyearborn() +"\n");

        System.out.println("Name :" + p2.Name);
        System.out.println("StudentId:" + p2.id);
        System.out.println("Age :" + p2.age);
        System.out.println("Yearborn: " + p2.getyearborn()+"\n");
        
    }
}