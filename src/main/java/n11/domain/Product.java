package n11.domain;

import java.math.BigDecimal;
import java.util.Objects;

public class Product {
    private final String name;
    private  final BigDecimal price;

    public Product (String name, BigDecimal price){
            if(name== null || name.isBlank()){
                throw new IllegalArgumentException("Product name cannot be blank");
            }
            if (price==null || price.signum()<0){
                throw new IllegalArgumentException("price cannot be null or negative");
            }
        this.name = name;
        this.price = price;
    }

    //dışarıdan sadece getirmeye izin veriyoruz.değiştirme yok
    public String getName(){return name;}
    public  BigDecimal getPrice(){return price;}


    //bu iki ürün aynı mı?
    @Override
    public boolean equals(Object o){
        if (this == o) return true;
        if (!(o instanceof Product)) return false;

        Product product = (Product) o;
        return name.equals(product.name) && price.equals(product.price);
    }


    //equels kullandığım için hashcode kullanmak zorundayım.
    @Override
    public int hashCode(){
        return Objects.hash(name, price);
    }
}
