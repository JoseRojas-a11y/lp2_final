/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package server.inventory.service.commands;

import server.inventory.service.InventoryServiceFacade;
import java.util.Map;

/**
 * UpdateStockCommand expects payload { "id":123, "stock": 10 }
 */
public class UpdateStockCommand implements Command {
    private final InventoryServiceFacade facade;
    private final Object payload;

    public UpdateStockCommand(InventoryServiceFacade facade, Object payload) {
        this.facade = facade;
        this.payload = payload;
    }

    @Override
    public void execute() {
        Map<?,?> map = (Map<?,?>) payload;
        Number idn = (Number) map.get("id");
        Number stockn = (Number) map.get("stock");
        if (idn == null || stockn == null) return;
        long id = idn.longValue();
        int stock = stockn.intValue();
        facade.updateProductStock(id, stock);
    }
}
