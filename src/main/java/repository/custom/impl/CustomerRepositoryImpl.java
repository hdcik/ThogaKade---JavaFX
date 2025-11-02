package repository.custom.impl;

import entity.CustomerEntity;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import dto.Customer;
import repository.custom.CustomerRepository;
import util.CrudUtil;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class CustomerRepositoryImpl implements CustomerRepository {

    ObservableList<CustomerEntity> customerObservableList = FXCollections.observableArrayList();

    @Override
    public List<CustomerEntity> getAll() throws SQLException {
        customerObservableList.clear();
        ResultSet resultSet = CrudUtil.execute("SELECT * FROM customer");

        while (resultSet.next()) {
            customerObservableList.add(new CustomerEntity(
                    resultSet.getString("id"),
                    resultSet.getString("name"),
                    resultSet.getString("address"),
                    resultSet.getDouble("salary")));
        }
        return customerObservableList;
    }

    @Override
    public Boolean save(CustomerEntity customer) throws SQLException {
         return CrudUtil.execute(
                 "INSERT INTO customer VALUES (?,?,?,?)",
                 customer.getId(),
                 customer.getName(),
                 customer.getAddress(),
                 customer.getSalary()
         );

    }

    @Override
    public Boolean update(CustomerEntity customer) throws SQLException {

        return CrudUtil.execute(
                "UPDATE customer SET name = ?, address = ?, salary = ? WHERE id = ?",
                customer.getName(),
                customer.getAddress(),
                customer.getSalary(),
                customer.getId());
    }

    @Override
    public Boolean delete(String id) throws SQLException {
        return CrudUtil.execute("DELETE FROM customer WHERE id = ?",
                id.trim());
    }

    @Override
    public CustomerEntity search(String id) throws SQLException {
        ResultSet resultSet = CrudUtil.execute("SELECT * FROM customer WHERE id = ?",id.trim());

        if (resultSet.next()){
            return new CustomerEntity(
                    resultSet.getString("id"),
                    resultSet.getString("name"),
                    resultSet.getString("address"),
                    resultSet.getDouble("salary")
            );
        }
        return null;
    }
}
