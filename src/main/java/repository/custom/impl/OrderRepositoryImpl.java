package repository.custom.impl;

import dBConnection.DBConnection;
import dto.Order;
import repository.custom.OrderRepository;
import service.custom.OrderDetailsService;
import service.custom.impl.ItemServiceImpl;
import service.custom.impl.OrderDetailsServiceImpl;
import service.custom.impl.OrderServiceImpl;
import util.CrudUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class OrderRepositoryImpl implements OrderRepository {
    @Override
    public String generateNextOrderID() throws SQLException {
        ResultSet resultSet = CrudUtil.execute("SELECT id  FROM orders ORDER BY id  DESC LIMIT 1");

        if (resultSet.next()){
            String lastID = resultSet.getString(1);
            int num = Integer.parseInt(lastID.substring(1));
            num++;

            return String.format("D%03d",num);
        }


        return "";
    }

    @Override
    public Boolean placeOrder(Order order) throws SQLException {

        Connection connection = DBConnection.getInstance().getConnection();
        connection.setAutoCommit(false);

        String sql = "INSERT INTO orders VALUES (?,?,?)";

        PreparedStatement psTm = connection.prepareStatement(sql);
        psTm.setObject(1, order.getId());
        psTm.setObject(2, order.getDate());
        psTm.setObject(3, order.getCustomerId());

        Boolean isOrderAdd = psTm.executeUpdate() > 0;

        if (!isOrderAdd) {
            connection.rollback();
            return false;
        }

        Boolean isOrdersAdd = new OrderDetailsServiceImpl().addOrderDetails(order.getOrderDetails());
        if (!isOrdersAdd) {
            connection.rollback();
            return false;
        }
        Boolean isStockUpdate = new ItemServiceImpl().updateStock(order.getOrderDetails());

        if (!isStockUpdate) {
            connection.rollback();
            return false;
        }
        connection.commit();
        connection.setAutoCommit(true);
        return false;

    }
}
