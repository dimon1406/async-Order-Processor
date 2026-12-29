import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class ClientOrderService {
    private final Map<Integer, List<String>> clientsWithOrders;

    ClientOrderService(ConcurrentHashMap<Integer, List<String>> clientsWithOrders){
        this.clientsWithOrders = clientsWithOrders;
    }

    public void addClient(Client client, List<String> products){
        clientsWithOrders.put(client.getId(), products);
    }

    public void getOrder(Client client){
        List<String> products = clientsWithOrders.get(client.getId());
        if(products == null){
            throw new IllegalArgumentException("Client is not found");
        }

        StringBuilder str = new StringBuilder();
        for(String product: products){
            str.append(product).append(" ");
        }

        System.out.println("Client products: "+ str.toString());
    }
}
