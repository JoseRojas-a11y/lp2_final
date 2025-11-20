/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package server.inventory.patterns.proxy;

import server.inventory.model.Product;
import server.inventory.repository.ProductDAO;

import java.sql.SQLException;
import java.util.List;

/**
 * Simple proxy that could add caching / access control.
 */
public class ProductRepositoryProxy {
    private final ProductDAO delegate;
    // simple in-memory cache (not thread safe for demo)
    private List<Product> cachedList = null;

    public ProductRepositoryProxy(ProductDAO delegate) {
        this.delegate = delegate;
    }

    public List<Product> findAll() throws SQLException {
        if (cachedList == null) {
            cachedList = delegate.findAll();
        }
        return cachedList;
    }

    public void invalidateCache() {
        cachedList = null;
    }
}
