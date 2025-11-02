package service.custom;

import dto.OrderDetails;

import java.sql.SQLException;
import java.util.List;

public interface OrderDetailsService {

    Boolean addOrderDetails(OrderDetails orderDetails) throws SQLException;
    Boolean addOrderDetails(List<OrderDetails> orderDetails) throws SQLException;
}
