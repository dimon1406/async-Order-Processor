import javax.naming.NameNotFoundException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class ProductService {
    private final HashMap<String, Double> products;

    ProductService(HashMap<String,Double> products){
        this.products=products;
    }

    public Double getPriceProduct(String nameProduct){
        if(!products.containsKey(nameProduct)){
            throw new IllegalArgumentException("This product  is not found: "+ nameProduct);
        }

        return products.get(nameProduct);
    }

    public void addProduct (String name, Double price){
        if (name == null || name.isBlank() || price <=0){
            throw new IllegalArgumentException("Ivalid product name or price");
        }

        products.put(name, price);
    }


}
