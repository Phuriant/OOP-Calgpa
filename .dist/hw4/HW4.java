import java.time.LocalDate;

public class HW4 {

    public String name;
    public int yearBorn;
    public int age;          //กำหนด att

    public void setName(String name) {
        this.name = name;
    }

    public void setYearBorn(int yearBorn) {
        this.yearBorn = yearBorn;
    }

    public void calculateAge() {
        int currentYear = LocalDate.now().getYear(); 
        this.age = currentYear - this.yearBorn;
    }

    public void printInfo() {
        System.out.println("Name: " + name);
        System.out.println("Year Born: " + yearBorn);
        System.out.println("Age: " + age);
    }

    public static void main(String[] args) {
        HW4 person = new HW4();
        person.setName("Phurinat");
        person.setYearBorn(2004);

        person.calculateAge();  
        person.printInfo();
    }



}
