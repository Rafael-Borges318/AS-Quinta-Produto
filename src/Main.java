import adapter.DatabaseStorage;
import domain.EntityInterface;
import domain.Product;
import service.ProductService;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.UUID;

public class Main {
    public static void main(String[] args) {
        ProductService productService = new ProductService();

        productService.create(
                new Product(productService.generateUUID(),
                        "SKU",
                        "asas",
                        new BigDecimal(2)));

        productService.listAll();
    }

}