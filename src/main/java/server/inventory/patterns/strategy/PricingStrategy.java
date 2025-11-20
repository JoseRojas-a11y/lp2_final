/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package server.inventory.patterns.strategy;

import server.inventory.model.Product;

public interface PricingStrategy {
    double computePrice(Product p);
}
