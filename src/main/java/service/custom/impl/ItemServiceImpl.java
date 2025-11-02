package service.custom.impl;

import dto.Item;
import dto.OrderDetails;
import entity.ItemEntity;
import org.modelmapper.ModelMapper;
import repository.RepositoryFactory;
import repository.SuperRepository;
import repository.custom.ItemRepository;
import service.custom.ItemService;
import util.CrudUtil;
import util.RepositoryType;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class ItemServiceImpl implements ItemService {

    private final ItemRepository itemRepository;
    private final ModelMapper mapper;

    public ItemServiceImpl(){
        this.itemRepository = RepositoryFactory.getInstance().getRepositoryType(RepositoryType.ITEM);
        mapper = new ModelMapper();
    }


    @Override
    public Boolean addItem (Item item) throws SQLException {
        ItemEntity entity = mapper.map(item, ItemEntity.class);
        return itemRepository.save(entity);
    }

    @Override
    public Boolean update(Item item) throws SQLException {
        ItemEntity entity = mapper.map(item, ItemEntity.class);
        return itemRepository.update(entity);
    }

    @Override
    public Boolean delete(String code) throws SQLException {
        return itemRepository.delete(code);
    }

    @Override
    public Item search(String code) throws SQLException {
        ItemEntity entity = itemRepository.search(code);
        return entity == null ? null : mapper.map(entity,Item.class);
    }

    @Override
    public List<Item> getAll() throws SQLException {
        List<ItemEntity> entities = itemRepository.getAll();
        return entities.stream().map(e ->mapper.map(e,Item.class)).collect(Collectors.toList());
    }

    @Override
    public List<String> getItemCode() throws SQLException {
        List<Item> all = getAll();

        ArrayList<String> itemCodeList = new ArrayList<>();

        all.forEach(Item->{
            itemCodeList.add(Item.getCode());
        });
        return itemCodeList;
    }

    public Boolean updateStock(List<OrderDetails> orderDetails) throws SQLException {
        for (OrderDetails details : orderDetails){
            Boolean isUpdate = updateStock(details);

            if (!isUpdate){
                return false;
            }
        }
        return true;
    }

    public Boolean updateStock(OrderDetails orderDetails) throws SQLException {

        String sql = "UPDATE item SET qtyOnHand = qtyOnHand - ? WHERE code = ?";
        return  CrudUtil.execute(sql, orderDetails.getQty(), orderDetails.getItemCode());


    }
}
