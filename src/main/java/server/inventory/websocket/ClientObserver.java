/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package server.inventory.websocket;

import server.inventory.model.Product;
import server.inventory.service.observer.InventoryObserver;
import com.google.gson.Gson;
import org.java_websocket.WebSocket;

public class ClientObserver implements InventoryObserver {
    private final WebSocket connection;
    private final Gson gson = new Gson();

    public ClientObserver(WebSocket connection) {
        this.connection = connection;
    }

    @Override
    public void onProductChanged(Product product, String eventType) {
        // Send a JSON notification
        try {
            String json = gson.toJson(new Notification(eventType, product));
            connection.send(json);
        } catch (Exception e) {
            // ignore
        }
    }

    // simple wrapper class for payload
    private static class Notification {
        public final String event;
        public final Product product;
        public Notification(String event, Product product) {
            this.event = event;
            this.product = product;
        }
    }
}

