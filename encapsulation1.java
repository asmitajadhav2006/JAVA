
class Student {

    private String name;
    private int age;

    // Setter methods
    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    // Getter methods
    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }
}

public class encapsulation1{

    public static void main(String[] args) {

        Student s = new Student();

        // Set values
        s.setName("Asmita");
        s.setAge(20);

        // Get values
        System.out.println("Student Name: " + s.getName());
        System.out.println("Student Age: " + s.getAge());
    }
}
