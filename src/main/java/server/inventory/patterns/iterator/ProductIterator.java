/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package server.inventory.patterns.iterator;

import server.inventory.model.Product;

import java.util.Iterator;
import java.util.List;

/**
 * Example iterator over Product list (wraps Java iterator).
 */
public class ProductIterator implements Iterator<Product> {
    private final Iterator<Product> it;

    public ProductIterator(List<Product> list) {
        this.it = list.iterator();
    }

    @Override
    public boolean hasNext() { return it.hasNext(); }

    @Override
    public Product next() { return it.next(); }

    @Override
    public void remove() { it.remove(); }
}

