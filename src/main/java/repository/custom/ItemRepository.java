package repository.custom;

import dto.Item;
import entity.ItemEntity;
import repository.CrudRepository;

public interface ItemRepository extends CrudRepository <ItemEntity,String> {
}
