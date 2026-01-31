package n11.pages;

import n11.domain.Product;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CartPage {
    private final List<Product> items = new ArrayList<>();

    // POM mantığında: "User action"
    public CartPage addProduct(Product product) {
        if (product == null) {
            throw new IllegalArgumentException("Product cannot be null");
        }
        items.add(product);
        return this;
    }

    public List<Product> getItems() {
        return Collections.unmodifiableList(items);
    }

    // POM mantığında: "Page behavior / calculation"
    public BigDecimal getTotal() {
        BigDecimal sum = items.stream()
                .map(Product::getPrice)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        if (items.size() >= 3) {
            // %10 indirim
            sum = sum.multiply(new BigDecimal("0.90"));
        }

        // Para formatı gibi: 2 decimal'e sabitleyelim
        return sum.setScale(2, RoundingMode.HALF_UP);
    }
}
