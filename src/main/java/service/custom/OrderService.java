package service.custom;

import dto.Order;
import service.SuperService;

import java.sql.SQLException;

public interface OrderService extends SuperService {

    String generateNextOrderID() throws SQLException;

    Boolean placeOrder(Order order) throws SQLException;
}
