/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package server.inventory.service.observer;

import server.inventory.model.Product;

public interface InventoryObserver {
    void onProductChanged(Product product, String eventType);
}
