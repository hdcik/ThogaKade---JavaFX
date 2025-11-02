package repository;

import repository.custom.CustomerRepository;
import repository.custom.ItemRepository;
import repository.custom.impl.CustomerRepositoryImpl;
import repository.custom.impl.ItemRepositoryImpl;
import repository.custom.impl.OrderDetailsRepositoryImpl;
import repository.custom.impl.OrderRepositoryImpl;
import util.RepositoryType;

public class RepositoryFactory {
    private static RepositoryFactory instance;
    private RepositoryFactory(){}

    public static RepositoryFactory getInstance(){
        return instance == null ? instance = new RepositoryFactory() : instance;
    }

    public <T extends SuperRepository>T getRepositoryType(RepositoryType type){
        switch (type){
            case CUSTOMER: return (T) new CustomerRepositoryImpl();
            case ITEM:return (T) new ItemRepositoryImpl();
            case ORDERDETAILS:return (T) new OrderDetailsRepositoryImpl();
            case ORDER:return (T) new OrderRepositoryImpl();

        }
        return null;
    }

}
