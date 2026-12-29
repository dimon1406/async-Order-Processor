import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class ProductService {
    private final Map<String, Double> products;

    ProductService(ConcurrentHashMap<String,Double> products){
        this.products=products;
    }

    public Double getPriceProduct(String nameProduct){
        if(nameProduct == null || nameProduct.isBlank()){
            throw new IllegalArgumentException("Product name must not be null or empty");
        }

        String cleanName = nameProduct.trim();

        Double price = products.get(cleanName);
        if (price == null) {
            throw new IllegalArgumentException("This product is not found: " + cleanName);
        }

        return price;
    }

    public void addProduct (String name, Double price){
        if (name == null || name.isBlank() || price <=0){
            throw new IllegalArgumentException("Ivalid product name or price");
        }

        products.put(name, price);
    }


}
