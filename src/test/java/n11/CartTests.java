package n11;

import n11.domain.Product;
import n11.pages.CartPage;
import org.testng.annotations.Test;


import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;

public class CartTests {
    @Test
    public void total_should_apply_10_percent_discount_when_3_or_more_items() {
        CartPage cart = new CartPage();

        cart.addProduct(new Product("Mouse", new BigDecimal("100.00")))
                .addProduct(new Product("Keyboard", new BigDecimal("200.00")))
                .addProduct(new Product("Headset", new BigDecimal("300.00")));

        // 100 + 200 + 300 = 600, %10 indirim => 540.00
        assertThat(cart.getTotal()).isEqualByComparingTo("540.00");
    }

    @Test
    public void total_should_not_apply_discount_when_less_than_3_items() {
        CartPage cart = new CartPage();

        cart.addProduct(new Product("Mouse", new BigDecimal("100.00")))
                .addProduct(new Product("Keyboard", new BigDecimal("200.00")));

        assertThat(cart.getTotal()).isEqualByComparingTo("300.00");
    }
}
