import java.util.Scanner;
import assets.ClientsData;
import assets.ClientServices;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ClientServices services = new ClientServices();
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
            scanner.nextLine();
            switch (option) {
                case 1: {
                    System.out.print("Name: ");
                    String name = scanner.nextLine();

                    System.out.print("Email: ");
                    String email = scanner.nextLine();

                    System.out.print("Phone number: ");
                    String phoneNumber = scanner.nextLine();

                    System.out.print("Address: ");
                    String address = scanner.nextLine();

                    ClientsData newClient = new ClientsData(name, email, phoneNumber, address);

                    services.createClient(newClient);

                    System.out.println("Client created. ID: " + newClient.getId());
                    break;
                }
                case 2: {
                    System.out.println("Enter the ID of the client to alter: ");
                    String id = scanner.nextLine();
                    System.out.println("Enter the updated name: ");
                    String name = scanner.nextLine();
                    System.out.println("Enter the updated email: ");
                    String email = scanner.nextLine();
                    System.out.println("Enter the updated phone number: ");
                    String phoneNumber = scanner.nextLine();
                    System.out.println("Enter the updated address: ");
                    String address = scanner.nextLine();
                    if (services.alterClient(id, name, email, phoneNumber, address)) {
                        System.out.println("Client information updated successfully.");
                    } else {
                        System.out.println("Client not found.");
                    }
                    break;
                }
                case 3: {
                    System.out.println("Enter the ID of the client to view details: ");
                    String id = scanner.nextLine();
                    services.viewClientDetails(id);
                    break;
                }
                case 4: {
                    System.out.print("Enter the ID of the client to remove: ");
                    String id = scanner.nextLine();
                    services.removeClient(id);
                    break;
                }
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