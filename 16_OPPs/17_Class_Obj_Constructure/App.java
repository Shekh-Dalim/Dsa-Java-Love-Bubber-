
class Student {

    //Property or Attribute
    public int id;
    public int age;
    public String name;

    // Default Constructor 
    public Student(){
        System.out.println("Default Constructor");
    }

    // Parameterised Constructor 
    public Student(int id, int age, String name){
        this.id = id;
        this.age = age;
        this.name = name;
    }

    // Copy Constructor
    public Student(Student scrObj){
        this.id = scrObj.id;  // Picup the id fron scrObj(A) and given to this.id.
        this.age = scrObj.age;
        this.name = scrObj.name;
    }


    //Method and Behaviour
    public void study(){
        System.out.println(name + "Studing");
    }

    public void sleep(){
        System.out.println(name + "Studing");
    }

    public void bunk(){
        System.out.println(name + "Studing");
    }


    
}


public class App {
    public static void main(String[] args) throws Exception {
        
        Student A = new Student(1,12,"Dalim");
        System.out.println(A.id);
        System.out.println(A.age);
        System.out.println(A.name);

        System.out.println();

        // Copy Constructor
        Student B = new Student(A);
        System.out.println(B.id);
        System.out.println(B.age);
        System.out.println(B.name);

    }
}
