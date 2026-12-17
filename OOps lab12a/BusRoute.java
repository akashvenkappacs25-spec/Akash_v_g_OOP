
import java.util.LinkedList;
import java.util.Scanner;

public class BusRoute {
    public static void main(String[] args) {
        LinkedList<String> stops = new LinkedList<>();
        Scanner sc = new Scanner(System.in);

        int choice, pos;
        String name;

        do {
            System.out.println("\n1. Add First");
            System.out.println("2. Add Last");
            System.out.println("3. Add at Position");
            System.out.println("4. Remove by Name");
            System.out.println("5. Remove by Position");
            System.out.println("6. Search Stop");
            System.out.println("7. Display Route");
            System.out.println("8. Exit");

            System.out.print("Enter Choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter Stop: ");
                    name = sc.nextLine();
                    stops.addFirst(name);
                    System.out.println("Stop Added");
                    break;

                case 2:
                    System.out.print("Enter Stop: ");
                    name = sc.nextLine();
                    stops.addLast(name);
                    System.out.println("Stop Added");
                    break;

                case 3:
                    System.out.print("Enter Stop: ");
                    name = sc.nextLine();

                    System.out.print("Enter Position (0-based): ");
                    pos = sc.nextInt();

                    if (pos >= 0 && pos <= stops.size()) {
                        stops.add(pos, name);
                        System.out.println("Stop Added");
                    } else {
                        System.out.println("Invalid Position");
                    }
                    break;

                case 4:
                    System.out.print("Enter Stop Name: ");
                    name = sc.nextLine();

                    if (stops.remove(name))
                        System.out.println("Stop Removed");
                    else
                        System.out.println("Stop Not Found");
                    break;

                case 5:
                    System.out.print("Enter Position: ");
                    pos = sc.nextInt();

                    if (pos >= 0 && pos < stops.size()) {
                        stops.remove(pos);
                        System.out.println("Stop Removed");
                    } else {
                        System.out.println("Invalid Position");
                    }
                    break;

                case 6:
                    System.out.print("Enter Stop Name: ");
                    name = sc.nextLine();

                    if (stops.contains(name))
                        System.out.println("Stop Found at Position: "
                                + stops.indexOf(name));
                    else
                        System.out.println("Stop Not Found");
                    break;

                case 7:
                    System.out.println("Bus Route: " + stops);
                    break;

                case 8:
                    System.out.println("Exiting");
                    break;

                default:
                    System.out.println("Invalid Choice");
            }
        } while (choice != 8);

        sc.close();
    }
}
