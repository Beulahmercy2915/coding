import java.util.*;
public class User
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter First Name: ");
        String firstName = sc.nextLine();

        System.out.print("Enter Last Name: ");
        String lastName = sc.nextLine();

        System.out.print("Enter PIN (numbers only): ");
        String pin = sc.nextLine();

        String userId = firstName.substring(0, 2).toLowerCase() +
                        lastName.substring(lastName.length() - 2).toLowerCase() +
                        pin.substring(pin.length() - 2);

        System.out.println("\nGenerated User ID: " + userId);
    }
}