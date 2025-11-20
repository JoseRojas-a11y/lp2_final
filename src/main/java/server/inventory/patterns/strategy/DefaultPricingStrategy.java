/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package server.inventory.patterns.strategy;

import server.inventory.model.Product;

/**
 * Default simple strategy: no discount
 */
public class DefaultPricingStrategy implements PricingStrategy {
    @Override
    public double computePrice(Product p) {
        // placeholder: in future implement promos
        return p.getPrice();
    }
}

