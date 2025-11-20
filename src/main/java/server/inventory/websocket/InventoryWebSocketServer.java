/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package server.inventory.websocket;

import server.inventory.model.Product;
import server.inventory.service.InventoryServiceFacade;
import server.inventory.service.commands.Command;
import com.google.gson.Gson;
import org.java_websocket.server.WebSocketServer;
import org.java_websocket.WebSocket;
import org.java_websocket.handshake.ClientHandshake;

import java.net.InetSocketAddress;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * WebSocket server that receives JSON commands from clients and notifies observers.
 * Implements Observer pattern: clients register (ClientObserver) when connected.
 */
public class InventoryWebSocketServer extends WebSocketServer {

    private final InventoryServiceFacade facade = InventoryServiceFacade.getInstance();
    private final Map<WebSocket, ClientObserver> clients = new ConcurrentHashMap<>();
    private final Gson gson = new Gson();

    public InventoryWebSocketServer(int port) {
        super(new InetSocketAddress(port));
    }

    @Override
    public void onOpen(WebSocket conn, ClientHandshake handshake) {
        ClientObserver obs = new ClientObserver(conn);
        clients.put(conn, obs);
        facade.registerObserver(obs);
        conn.send("{\"type\":\"welcome\",\"msg\":\"connected\"}");
    }

    @Override
    public void onClose(WebSocket conn, int code, String reason, boolean remote) {
        ClientObserver obs = clients.remove(conn);
        if (obs != null) {
            facade.unregisterObserver(obs);
        }
    }

    @Override
    public void onMessage(WebSocket conn, String message) {
        // Expecting JSON like: { "command":"createProduct", "payload":{...} }
        try {
            Map<?,?> map = gson.fromJson(message, Map.class);
            String commandType = (String) map.get("command");
            Object payload = map.get("payload");

            Command cmd = facade.createCommand(commandType, payload);
            if (cmd != null) {
                cmd.execute();
                conn.send(gson.toJson(Map.of("status","ok","command",commandType)));
            } else {
                conn.send(gson.toJson(Map.of("status","error","message","Unknown command")));
            }
        } catch (Exception ex) {
            conn.send(gson.toJson(Map.of("status","error","message", ex.getMessage())));
        }
    }

    @Override
    public void onError(WebSocket conn, Exception ex) {
        ex.printStackTrace();
    }

    @Override
    public void onStart() {
        System.out.println("WebSocket server started successfully.");
    }
}

