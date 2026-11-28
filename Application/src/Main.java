import java.util.Scanner;
import assets.ClientsData;
import assets.ClientServices;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ClientsData Data = new ClientsData("name", "email", "phoneNumber", "address");
        ClientServices Services = new ClientServices();
        int option;

        do {
            System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
            System.out.println("Please select an option from the list below:");
            System.out.println("1. Create a new client");
            System.out.println("2. Alter client information");
            System.out.println("3. View client details");
            System.out.println("4. Remove a client");
            System.out.println("5. Exit");
            System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
            option = scanner.nextInt();
            if (option < 1 || option > 5) {
                System.out.println("Invalid option. Please select a valid option from the list.");
            }
            switch (option) {
                case 1:
                    Services.createClient();
                    break;
                case 2:
                    Services.alterClient();
                    break;
                case 3:
                    Services.viewClientDetails();
                    break;
                case 4:
                    Services.removeClient();
                    break;
                case 5:
                    System.out.println("Exiting ClientHub. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid option. Please select a valid option from the list.");
            }
        } while (option != 5);
        scanner.close();
    }
}
