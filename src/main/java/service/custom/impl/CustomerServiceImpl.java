package service.custom.impl;

import dto.Customer;
import entity.CustomerEntity;
import org.modelmapper.ModelMapper;
import repository.RepositoryFactory;
import repository.custom.CustomerRepository;
import service.custom.CustomerService;
import util.RepositoryType;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository customerRepository;
    private final ModelMapper mapper;

    public CustomerServiceImpl(){
        this.customerRepository = RepositoryFactory.getInstance().getRepositoryType(RepositoryType.CUSTOMER);
        this.mapper =  new ModelMapper();
    }


    @Override
    public Boolean addCustomer(Customer customer) throws SQLException {
        CustomerEntity entity = mapper.map(customer, CustomerEntity.class);
        return customerRepository.save(entity);

    }

    @Override
    public Boolean update(Customer customer) throws SQLException {
        CustomerEntity entity =mapper.map(customer, CustomerEntity.class);
        return customerRepository.update(entity);
    }

    @Override
    public Boolean delete(String id) throws SQLException {
        return customerRepository.delete(id);
    }

    @Override
    public Customer search(String id) throws SQLException {
        CustomerEntity entity = customerRepository.search(id);
        return entity == null ? null : mapper.map(entity,Customer.class);
    }

    @Override
    public List<Customer> getAll() throws SQLException {
        List<CustomerEntity> entities = customerRepository.getAll();

        return entities.stream().map(e -> mapper.map(e,Customer.class)).collect(Collectors.toList());
    }

    @Override
    public List<String> getCustomerId() throws SQLException {

        List<Customer> all = getAll();
        ArrayList<String> customerIDList = new ArrayList<>();

        all.forEach(customer -> {
            customerIDList.add(customer.getId());
        });

        return customerIDList;
    }
}
