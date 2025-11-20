package server.inventory.service.commands;

import server.inventory.model.Product;
import server.inventory.service.InventoryServiceFacade;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.lang.reflect.Type;
import java.util.Map;

public class CreateProductCommand implements Command {

    private final InventoryServiceFacade facade;
    private final Object payload;
    private final Gson gson = new Gson();

    public CreateProductCommand(InventoryServiceFacade facade, Object payload) {
        this.facade = facade;
        this.payload = payload;
    }

    @Override
    public void execute() {

        // Convertir el payload a Map<String, Object> de forma segura
        Type mapType = new TypeToken<Map<String, Object>>(){}.getType();
        Map<String, Object> map = gson.fromJson(gson.toJson(payload), mapType);

        String sku = map.get("sku") != null ? map.get("sku").toString() : "";
        String name = map.get("name") != null ? map.get("name").toString() : "";
        String description = map.get("description") != null ? map.get("description").toString() : "";

        double price = 0;
        if (map.get("price") instanceof Number n) {
            price = n.doubleValue();
        }

        int stock = 0;
        if (map.get("stock") instanceof Number n) {
            stock = n.intValue();
        }

        Product p = new Product.Builder()
                .sku(sku)
                .name(name)
                .description(description)
                .price(price)
                .stock(stock)
                .build();

        facade.createProduct(p);
    }
}

