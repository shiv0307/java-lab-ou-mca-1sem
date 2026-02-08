class ClientThread extends Thread {
    int clientId;

    ClientThread(int id) {
        clientId = id;
    }

    public void run() {
        System.out.println("Client " + clientId + " sending request to server");
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            System.out.println(e);
        }
        System.out.println("Client " + clientId + " received response from server");
    }
}

class ServerThread extends Thread {

    public void run() {
        System.out.println("Server is processing client request");
        try {
            Thread.sleep(1500);
        } catch (InterruptedException e) {
            System.out.println(e);
        }
        System.out.println("Server finished processing request");
    }
}

class ClientServerDemo {
    public static void main(String[] args) {

        ClientThread c1 = new ClientThread(1);
        ClientThread c2 = new ClientThread(2);
        ServerThread server = new ServerThread();

        c1.start();
        c2.start();
        server.start();
    }
}
