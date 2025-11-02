package service.custom.impl;

import dto.Order;
import dto.OrderDetails;
import repository.RepositoryFactory;
import repository.custom.OrderRepository;
import repository.custom.impl.OrderDetailsRepositoryImpl;
import service.custom.ItemService;
import service.custom.OrderDetailsService;
import service.custom.OrderService;
import util.RepositoryType;

import java.sql.SQLException;
import java.util.List;

public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository = RepositoryFactory.getInstance().getRepositoryType(RepositoryType.ORDER);
    private final  OrderDetailsService orderDetailsService = (OrderDetailsService) new OrderDetailsServiceImpl();
    private final ItemService itemService = new ItemServiceImpl();



    public String generateNextOrderID() throws SQLException {
        return orderRepository.generateNextOrderID();

    }

    @Override
    public Boolean placeOrder(Order order) throws SQLException {
        Boolean isOrderSave = orderRepository.placeOrder(order);
        if (!isOrderSave) return false;

        Boolean isDetailsSave = orderDetailsService.addOrderDetails(order.getOrderDetails());
        if (!isDetailsSave) return false;

       Boolean isStockUpdate =  itemService.updateStock(order.getOrderDetails());

       if (!isStockUpdate)return false;

       return true;
    }


}
