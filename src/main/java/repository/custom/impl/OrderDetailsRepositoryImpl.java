package repository.custom.impl;

import dto.OrderDetails;
import repository.custom.OrderDetailsRepository;
import util.CrudUtil;

import java.sql.SQLException;
import java.util.List;

public class OrderDetailsRepositoryImpl implements OrderDetailsRepository {
    @Override
    public Boolean addOrderDetails(OrderDetails orderDetails) throws SQLException {
        return CrudUtil.execute("INSERT INTO orderdetail (orderId, itemCode, qty, unitPrice) VALUES (?, ?, ?, ?)",
                orderDetails.getId(),
                orderDetails.getItemCode(),
                orderDetails.getQty(),
                orderDetails.getUnitPrice()
        );
    }

    @Override
    public Boolean addOrderDetails(List<OrderDetails> orderDetailsList) throws SQLException {
        for (OrderDetails details : orderDetailsList){
            Boolean added = addOrderDetails(details);

            if (!added)return false;

        }
        return true;
    }
}
