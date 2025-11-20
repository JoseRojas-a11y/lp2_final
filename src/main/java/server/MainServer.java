package server;

import server.inventory.websocket.InventoryWebSocketServer;

public class MainServer {
    public static void main(String[] args) {
        int port = 8887; // puerto WebSocket
        InventoryWebSocketServer server = new InventoryWebSocketServer(port);
        server.start();
        System.out.println("Inventory WebSocket server started on port: " + port);
        // keep alive: in real deploy usa un servicio que administre lifecycle
    }
}