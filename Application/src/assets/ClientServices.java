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

    public void alterClient() {
        // Code to alter client information
    }

    public void viewClientDetails() {
        clientData.viewdata();
    }

    public void removeClient() {
        // Code to remove a client
    }
}
