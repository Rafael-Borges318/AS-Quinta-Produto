import domain.Product;

import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {
        Product product = new Product();
        Product product2 = new Product();
        Product product3 = new Product();

        product.setName("Celular");
        product.setSku("TSH-BLK-002-SM");
        product.setPrice(new BigDecimal("1000"));
        product.setPrice(new BigDecimal("999"));

        product2.setName("fone");
        product2.setSku("TSH-BLK-003-SM");
        product2.setPrice(new BigDecimal("150"));
        product2.setPrice(new BigDecimal("100"));

        product3.setName("carregador");
        product3.setSku("TSH-BLK-004-SM");
        product3.setPrice(new BigDecimal("90"));
        product3.setPrice(new BigDecimal("70"));

        System.out.println(product.toString());
        System.out.println(product2.toString());
        System.out.println(product3.toString());
    }
}