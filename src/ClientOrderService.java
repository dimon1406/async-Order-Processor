import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class ClientOrderService {
    private final Map<Integer, String> clientsWithOrders;
    private final ProductService prdService;

    ClientOrderService(ConcurrentHashMap<Integer,String> clientsWithOrders, ProductService prdService){
        this.clientsWithOrders = clientsWithOrders;
        this.prdService = prdService;
    }

    public void addClient(Client client, String product){
        if (prdService.getPriceProduct(product)== null){
            throw new IllegalArgumentException("Product is not found in a ProductService");
        }

        clientsWithOrders.put(client.getId(), product);
    }

    public void remoceClient(int id){
        clientsWithOrders.remove(id);
    }

    public void getOrder(Client client){
        String product = clientsWithOrders.get(client.getId());

        if(product==null || product.isBlank()){
            throw new IllegalArgumentException("Product is not found");
        }

        System.out.println("Client chose product: "+ product);
    }

}
