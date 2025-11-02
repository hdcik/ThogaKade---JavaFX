package service.custom;

import dto.Customer;
import dto.Item;
import dto.OrderDetails;
import repository.CrudRepository;
import service.SuperService;

import java.sql.SQLException;
import java.util.List;

public interface ItemService extends SuperService {

    Boolean addItem(Item item) throws SQLException;
    Boolean update(Item item) throws SQLException;
    Boolean delete(String code) throws SQLException;
    Item search(String code) throws SQLException;
    List<Item> getAll() throws SQLException;

    List<String> getItemCode() throws SQLException;

    Boolean updateStock(List<OrderDetails> orderDetails) throws SQLException;
}
