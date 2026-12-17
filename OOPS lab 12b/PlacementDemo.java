
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Scanner;

class Student {
    String USN, Name, Branch;
    double CGPA;

    Student(String usn, String name, String branch, double cgpa) {
        USN = usn;
        Name = name;
        Branch = branch;
        CGPA = cgpa;
    }

    void display() {
        System.out.println("USN: " + USN);
        System.out.println("Name: " + Name);
        System.out.println("Branch: " + Branch);
        System.out.println("CGPA: " + CGPA);
    }
}

public class PlacementDemo {
    public static void main(String[] args) {
        ArrayList<Student> list = new ArrayList<>();
        HashMap<String, Student> map = new HashMap<>();
        Scanner sc = new Scanner(System.in);

        int choice;

        do {
            System.out.println("\n1. Register Student");
            System.out.println("2. Search by USN");
            System.out.println("3. Remove Student");
            System.out.println("4. Display All Students");
            System.out.println("5. Exit");

            System.out.print("Enter Choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter USN: ");
                    String usn = sc.nextLine();

                    if (map.containsKey(usn)) {
                        System.out.println("Student Already Registered");
                        break;
                    }

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Branch: ");
                    String branch = sc.nextLine();

                    System.out.print("Enter CGPA: ");
                    double cgpa = sc.nextDouble();
                    sc.nextLine();

                    Student s = new Student(usn, name, branch, cgpa);

                    list.add(s);
                    map.put(usn, s);

                    System.out.println("Student Registered");
                    break;

                case 2:
                    System.out.print("Enter USN: ");
                    usn = sc.nextLine();

                    Student found = map.get(usn);

                    if (found != null)
                        found.display();
                    else
                        System.out.println("Student Not Found");
                    break;

                case 3:
                    System.out.print("Enter USN: ");
                    usn = sc.nextLine();

                    Student removed = map.remove(usn);

                    if (removed != null) {
                        list.remove(removed);
                        System.out.println("Student Removed");
                    } else {
                        System.out.println("Student Not Found");
                    }
                    break;

                case 4:
                    Iterator<Student> it = list.iterator();

                    while (it.hasNext()) {
                        Student st = it.next();
                        st.display();
                        System.out.println();
                    }
                    break;

                case 5:
                    System.out.println("Exiting");
                    break;

                default:
                    System.out.println("Invalid Choice");
            }
        } while (choice != 5);

        sc.close();
    }
}
