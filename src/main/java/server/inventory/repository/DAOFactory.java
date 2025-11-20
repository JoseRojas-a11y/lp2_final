/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package server.inventory.repository;

/**
 * Factory Method to create DAO implementations.
 */
public class DAOFactory {
    public static ProductDAO createProductDAO() {
        return new ProductDAO();
    }
}

