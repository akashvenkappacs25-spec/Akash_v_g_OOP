class Student {
    String USN;
    String Name;

    Student(String usn, String name) {
        USN = usn;
        Name = name;
    }
    void display() {
        System.out.println("USN : " + USN);
        System.out.println("Name : " + Name);
    }
}

public class Main9 {
    public static void main(String[] args) {

        Student s1 = new Student("1AB23CS001", "Rahul");
        Student s2 = new Student("1AB23CS002", "Priya");
        Student s3 = new Student("1AB23CS003", "Kiran");

        System.out.println("Student 1");
        s1.display();
        
        System.out.println("\nStudent 2");
        s2.display();
        
        System.out.println("\nStudent 3");
        s3.display();
    }
}
