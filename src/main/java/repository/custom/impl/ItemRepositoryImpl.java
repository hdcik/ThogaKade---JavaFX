package repository.custom.impl;

import entity.ItemEntity;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import dto.Item;
import repository.custom.ItemRepository;
import util.CrudUtil;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class ItemRepositoryImpl implements ItemRepository {

    ObservableList<ItemEntity> itemObservableList = FXCollections.observableArrayList();
    @Override
    public List<ItemEntity> getAll() throws SQLException {
        itemObservableList.clear();
        ResultSet resultSet = CrudUtil.execute("SELECT * FROM item");

        while (resultSet.next()){
            itemObservableList.add(new ItemEntity(
                    resultSet.getString("code"),
                    resultSet.getString("description"),
                    resultSet.getDouble("unitPrice"),
                    resultSet.getDouble("qtyOnHand")));
        }
        return itemObservableList;
    }

    @Override
    public Boolean save(ItemEntity item) throws SQLException {
        return CrudUtil.execute(
                "INSERT INTO item VALUES (?,?,?,?)",
                item.getCode(),
                item.getDescription(),
                item.getUnitPrice(),
                item.getQtyOnHand()
        );
    }

    @Override
    public Boolean update(ItemEntity item) throws SQLException {
        return CrudUtil.execute(
                "UPDATE item SET description = ?, unitPrice = ?, qtyOnHand = ? WHERE code = ?",

                item.getDescription(),
                item.getUnitPrice(),
                item.getQtyOnHand(),
                item.getCode());
    }

    @Override
    public Boolean delete(String code) throws SQLException {
        return CrudUtil.execute("DELETE FROM item WHERE code = ?",
                code.trim());
    }

    @Override
    public ItemEntity search(String code) throws SQLException {
        ResultSet resultSet = CrudUtil.execute("SELECT * FROM item WHERE code = ?", code.trim());

        if (resultSet.next()){
            return new ItemEntity(
                    resultSet.getString("code"),
                    resultSet.getString("description"),
                    resultSet.getDouble("unitPrice"),
                    resultSet.getDouble("qtyOnHand"));
        }
        return null;
    }
}
