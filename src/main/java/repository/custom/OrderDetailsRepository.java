package repository.custom;

import dto.OrderDetails;
import repository.SuperRepository;

import java.sql.SQLException;
import java.util.List;

public interface OrderDetailsRepository extends SuperRepository {

    Boolean addOrderDetails(OrderDetails orderDetails) throws SQLException;
    Boolean addOrderDetails(List<OrderDetails> orderDetails) throws SQLException;
}
