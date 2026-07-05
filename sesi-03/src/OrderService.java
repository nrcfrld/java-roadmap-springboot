// class Service berhubungan sama sebuah bisnis logic

import java.util.ArrayList;
import java.util.List;

public class OrderService {
    List<Order> orders = new ArrayList<>();

    public void addOrder(Order order){
        // Validasi data order
        orders.add(order);
    }

    public List<Order> getOrders(){
        return orders;
    }

    void deleteOrder(String id){
        for(int i = 0; i < orders.size(); i++){
            if(orders.get(i).id.equals(id)){
                orders.remove(i);
                break;
            }
        }
    }

    void updateOrder(String id, Order newOrder){
        for(int i = 0; i < orders.size(); i++){
            if(orders.get(i).id.equals(id)){
                orders.set(i, newOrder);
                break;
            }
        }
    }
}
