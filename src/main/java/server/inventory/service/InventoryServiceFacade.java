/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package server.inventory.service;

import server.inventory.model.Product;
import server.inventory.repository.DAOFactory;
import server.inventory.repository.ProductDAO;
import server.inventory.service.commands.*;
import server.inventory.service.observer.InventoryObserver;
import server.inventory.patterns.proxy.ProductRepositoryProxy;
import server.inventory.patterns.strategy.DefaultPricingStrategy;
import server.inventory.patterns.strategy.PricingStrategy;

import java.sql.SQLException;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/**
 * Facade providing a simplified API for controllers/WS server.
 * Also acts as Subject in Observer pattern.
 */
public class InventoryServiceFacade {

    private static InventoryServiceFacade instance;
    private final ProductDAO productDAO;
    private final List<InventoryObserver> observers = new CopyOnWriteArrayList<>();
    private final PricingStrategy pricingStrategy = new DefaultPricingStrategy();
    private final ProductRepositoryProxy proxy;

    private InventoryServiceFacade() {
        this.productDAO = DAOFactory.createProductDAO();
        this.proxy = new ProductRepositoryProxy(productDAO); // Proxy example
    }

    public static synchronized InventoryServiceFacade getInstance() {
        if (instance == null) instance = new InventoryServiceFacade();
        return instance;
    }

    // Observer registration
    public void registerObserver(InventoryObserver o) { observers.add(o); }
    public void unregisterObserver(InventoryObserver o) { observers.remove(o); }

    private void notifyProductChanged(Product p, String eventType) {
        for (InventoryObserver o : observers) o.onProductChanged(p, eventType);
    }

    // Facade methods that use DAO and notify observers
    public Product createProduct(Product p) {
        try {
            Product saved = productDAO.save(p);
            notifyProductChanged(saved, "CREATED");
            return saved;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public boolean updateProductStock(Long id, int newStock) {
        try {
            boolean ok = productDAO.updateStock(id, newStock);
            if (ok) {
                Product p = productDAO.findById(id);
                notifyProductChanged(p, "STOCK_UPDATED");
            }
            return ok;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public List<Product> listAllProducts() {
        try {
            return proxy.findAll(); // via proxy
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    // Command factory (Factory Method for Command creation)
    public Command createCommand(String type, Object payload) {
        return switch (type) {
            case "createProduct" -> new CreateProductCommand(this, payload);
            case "updateStock" -> new UpdateStockCommand(this, payload);
            default -> null;
        };
    }

    // Strategy usage
    public double applyPricing(Product p) {
        return pricingStrategy.computePrice(p);
    }
}
