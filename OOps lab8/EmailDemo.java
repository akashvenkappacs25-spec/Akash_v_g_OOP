
import java.util.Scanner;

public class EmailDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Email: ");
        String email = sc.nextLine();

        System.out.println("Length: " + email.length());

        int pos = email.indexOf('@');

        if (pos != -1) {
            String username = email.substring(0, pos);
            String domain = email.substring(pos + 1);

            System.out.println("Username: " + username);
            System.out.println("Domain: " + domain);

            if (domain.equalsIgnoreCase("bmsce.ac.in"))
                System.out.println("Valid Institution Email");
            else
                System.out.println("Invalid Institution Email");
        } else {
            System.out.println("Email does not contain @");
        }

        String lower = email.toLowerCase();
        System.out.println("Lowercase: " + lower);

        System.out.print("Enter Prefix: ");
        String prefix = sc.nextLine();

        if (email.startsWith(prefix))
            System.out.println("Starts with Prefix");
        else
            System.out.println("Does not Start with Prefix");

        if (email.endsWith("bmsce.ac.in"))
            System.out.println("Ends with Valid Domain");
        else
            System.out.println("Invalid Ending");

        String updated = email.replace(
                "bmsce.ac.in", "cse.bmsce.ac.in");

        System.out.println("Updated Email: " + updated);

        System.out.print("Enter Sequence to Search: ");
        String sequence = sc.nextLine();

        if (email.contains(sequence))
            System.out.println("Sequence Found");
        else
            System.out.println("Sequence Not Found");

        String trimmed = email.trim();
        System.out.println("Trimmed Email: " + trimmed);

        System.out.print("Enter Another Email: ");
        String email2 = sc.nextLine();

        if (trimmed.equalsIgnoreCase(email2.trim()))
            System.out.println("Emails are Identical");
        else
            System.out.println("Emails are Different");

        sc.close();
    }
}
