package repository.custom;

import dto.Order;
import repository.SuperRepository;

import java.sql.SQLException;

public interface OrderRepository extends SuperRepository {

    String generateNextOrderID() throws SQLException;

    Boolean placeOrder(Order order) throws SQLException;
}
