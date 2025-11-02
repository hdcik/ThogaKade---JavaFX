package service.custom.impl;

import dto.OrderDetails;
import repository.RepositoryFactory;
import repository.custom.OrderDetailsRepository;
import service.custom.OrderDetailsService;
import util.CrudUtil;
import util.RepositoryType;

import java.sql.SQLException;
import java.util.List;

public class OrderDetailsServiceImpl implements OrderDetailsService {

    private final OrderDetailsRepository repository = RepositoryFactory.getInstance().getRepositoryType(RepositoryType.ORDERDETAILS);


    public Boolean addOrderDetails(List<OrderDetails> orderDetails) throws SQLException {
        return repository.addOrderDetails(orderDetails);
    }

    public Boolean addOrderDetails(OrderDetails orderDetailsList) throws SQLException {
      return repository.addOrderDetails(orderDetailsList);

    }
}
