
import java.util.Scanner;

enum Result {
    PASS, FAIL, ABSENT
}

class Student {
    String USN, Name;
    Integer Marks;
    Result status;

    Student(String usn, String name, Integer marks) {
        USN = usn;
        Name = name;
        Marks = marks;
    }

    void calculateResult() {
        int m = Marks;

        if (m == -1)
            status = Result.ABSENT;
        else if (m >= 40)
            status = Result.PASS;
        else
            status = Result.FAIL;
    }

    void display() {
        System.out.println("USN: " + USN);
        System.out.println("Name: " + Name);
        System.out.println("Marks: " + Marks);
        System.out.println("Result: " + status);
    }
}

public class ResultDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter USN: ");
        String usn = sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Marks (-1 for Absent): ");
        int m = sc.nextInt();

        Integer marks = m;

        Student s = new Student(usn, name, marks);
        s.calculateResult();
        s.display();

        sc.close();
    }
}
