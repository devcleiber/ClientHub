package assets;

import java.util.ArrayList;

public class ClientServices {
    private ArrayList<ClientsData> clients;
    private ClientsData clientData;

    public ClientServices() {
        this.clients = new ArrayList<>();
    }

    public void createClient(ClientsData client) {
        clients.add(client);
    }

    public boolean alterClient(String id, String name, String email, String phoneNumber, String address) {
        for (ClientsData client : clients) {
            if (client.getId().equals(id)) {
                client.setName(name);
                client.setEmail(email);
                client.setPhoneNumber(phoneNumber);
                client.setAddress(address);
                return true;
            }
        }
        return false;
    }

    public void viewClientDetails() {
        clientData.viewdata();
    }

    public boolean removeClient(String id) {
        boolean removed = clients.removeIf(client -> client.getId().equals(id));

        if (removed) {
            System.out.println("Client removed successfully.");
        } else {
            System.out.println("Client not found.");
        }

        return removed;
    }

}
