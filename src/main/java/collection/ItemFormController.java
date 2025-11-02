package collection;

import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import dto.Item;
import service.ServiceFactory;
import service.custom.ItemService;
import util.ServiceType;

import java.sql.SQLException;
import java.util.List;

public class ItemFormController {

    @FXML
    private TableColumn<?, ?> colDescription;

    @FXML
    private TableColumn<?, ?> colQTYOnHand;

    @FXML
    private TableColumn<?, ?> colUnitPrice;

    @FXML
    private TableColumn<?, ?> colcode;

    @FXML
    private TableView<Item> tblItem;

    @FXML
    private TextField txtCode;

    @FXML
    private TextArea txtDescription;

    @FXML
    private TextField txtQTYOnHand;

    @FXML
    private TextField txtUnitPrice;

    ItemService itemService = ServiceFactory.getInstance().getServiceType(ServiceType.ITEM);

    @FXML
    void addOnAction(ActionEvent event) {


        try {
            itemService.addItem(new Item(
                    txtCode.getText(),
                    txtDescription.getText(),
                    Double.parseDouble(txtUnitPrice.getText()),
                    Double.parseDouble(txtQTYOnHand.getText())
            ));
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        clearOnAction(event);
        loadOnAction(event);

    }

    @FXML
    void clearOnAction(ActionEvent event) {
        txtCode.clear();
        txtDescription.clear();
        txtUnitPrice.clear();
        txtQTYOnHand.clear();

    }

    @FXML
    void deleteOnAction(ActionEvent event) {

        try {
            itemService.delete(txtCode.getText());
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        clearOnAction(event);
        loadOnAction(event);

    }

    @FXML
    void loadOnAction(ActionEvent event) {


        try {
            List<Item> all = itemService.getAll();

            colcode.setCellValueFactory(new PropertyValueFactory<>("code"));
            colDescription.setCellValueFactory(new PropertyValueFactory<>("description"));
            colUnitPrice.setCellValueFactory(new PropertyValueFactory<>("unitPrice"));
            colQTYOnHand.setCellValueFactory(new PropertyValueFactory<>("qtyOnHand"));

            tblItem.setItems(FXCollections.observableArrayList(all));
            tblItem.refresh();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    void searchOnAction(ActionEvent event) {


        try {
            Item item = itemService.search(txtCode.getText());

            if (item !=null){
                txtDescription.setText(item.getDescription());
                txtUnitPrice.setText(String.valueOf(item.getUnitPrice()));
                txtQTYOnHand.setText(String.valueOf(item.getQtyOnHand()));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    void updateOnAction(ActionEvent event) {

        try {
            itemService.update(new Item(
                    txtCode.getText(),
                    txtDescription.getText(),
                    Double.parseDouble(txtUnitPrice.getText()),
                    Double.parseDouble(txtQTYOnHand.getText())
            ));
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        loadOnAction(event);
        clearOnAction(event);
    }

}
