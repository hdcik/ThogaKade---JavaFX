package service.custom;

import dto.Customer;
import repository.CrudRepository;
import service.SuperService;

import java.sql.SQLException;
import java.util.List;

public interface CustomerService extends SuperService{


    Boolean addCustomer(Customer customer) throws SQLException;
    Boolean update(Customer customer) throws SQLException;
    Boolean delete(String id) throws SQLException;
    Customer search(String id) throws SQLException;
    List<Customer> getAll() throws SQLException;


    List<String> getCustomerId() throws SQLException;
}
