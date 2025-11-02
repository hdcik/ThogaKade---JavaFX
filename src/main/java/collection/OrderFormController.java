package collection;

import dto.*;
import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.util.Duration;
import service.ServiceFactory;
import service.SuperService;
import service.custom.CustomerService;
import service.custom.ItemService;
import service.custom.OrderService;
import util.ServiceType;

import java.net.URL;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.ResourceBundle;

public class OrderFormController implements Initializable {

    @FXML
    private ComboBox cmbCustomerId;

    @FXML
    private ComboBox cmbItemID;

    @FXML
    private TableColumn colDescription;

    @FXML
    private TableColumn colItemCode;

    @FXML
    private TableColumn colQTYOnHand;

    @FXML
    private TableColumn colTotal;

    @FXML
    private TableColumn colUnitPrice;

    @FXML
    private TableView tblOrder;

    @FXML
    private TextField txtAddress;

    @FXML
    private TextField txtCustomerName;

    @FXML
    private Label txtDate;

    @FXML
    private TextArea txtDescription;

    @FXML
    private Label txtNetTotal;

    @FXML
    private TextField txtOrderId;

    @FXML
    private TextField txtQTY;

    @FXML
    private TextField txtStock;

    @FXML
    private Label txtTime;

    @FXML
    private TextField txtUnitPrice;

    List<CartTm> cartTms = new ArrayList<>();


    CustomerService customerService = ServiceFactory.getInstance().getServiceType(ServiceType.CUSTOMER);
    ItemService itemService = ServiceFactory.getInstance().getServiceType(ServiceType.ITEM);
    OrderService orderService = ServiceFactory.getInstance().getServiceType(ServiceType.ORDER);

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

        colItemCode.setCellValueFactory(new PropertyValueFactory<>("code"));
        colDescription.setCellValueFactory(new PropertyValueFactory<>("description"));
        colQTYOnHand.setCellValueFactory(new PropertyValueFactory<>("qty"));
        colUnitPrice.setCellValueFactory(new PropertyValueFactory<>("unitPrice"));
        colTotal.setCellValueFactory(new PropertyValueFactory<>("total"));

        dateAndTime();
        lordCustomerId();
        lordItemCode();
        generateOrderID();

        cmbCustomerId.getSelectionModel().selectedItemProperty().addListener((observableValue, oldValue, newValue) -> {
            setCustomerNewValue((String) newValue);
        });

        cmbItemID.getSelectionModel().selectedItemProperty().addListener((observableValue, oldValue, newValue) -> {
            setItemNewValue((String) newValue);
        });


    }


    @FXML
    void addToCartOnAction(ActionEvent event) {
        String itemCode = cmbItemID.getValue().toString();
        String description = txtDescription.getText();
        Integer qtyOnHand = Integer.parseInt(txtQTY.getText());
        Double unitPrice = Double.parseDouble(txtUnitPrice.getText());
        Double total = qtyOnHand*unitPrice;

       cartTms.add( new CartTm(itemCode,description,qtyOnHand,unitPrice,total));

       tblOrder.setItems(FXCollections.observableArrayList(cartTms));

       calNetTotal();

    }

    @FXML
    void placeOrderOnAction(ActionEvent event) throws SQLException {
        String orderId = txtOrderId.getText();
        String date = txtDate.getText();
        String customerID = cmbCustomerId.getValue().toString();

        List<OrderDetails>orderDetails = new ArrayList<>();

        cartTms.forEach(cartTm -> {
            orderDetails.add(
                    new OrderDetails(
                            orderId,
                            cartTm.getCode(),
                            cartTm.getQty(),
                            cartTm.getUnitPrice()
                    )
            );
        });
        Order order = new Order(orderId,date,customerID,orderDetails);

        orderService.placeOrder(order);
    }

    public void dateAndTime(){
        LocalDate date = LocalDate.now();
        txtDate.setText(String.valueOf(date));

        //--------------Time-----------

        Timeline timeline = new Timeline(
                new KeyFrame(Duration.ZERO , e->{
                    LocalTime now = LocalTime.now();
                    txtTime.setText(now.getHour()+" : "+now.getMinute()+" : "+now.getSecond());
                }),
                new KeyFrame(Duration.seconds(1))
        );
        timeline.setCycleCount(Animation.INDEFINITE);
        timeline.play();
    }

    public void lordCustomerId(){
        try {
            List<String> customerID = customerService.getCustomerId();
            cmbCustomerId.setItems(FXCollections.observableArrayList(customerID));
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void lordItemCode(){
        try {
            List<String> itemCode =  itemService.getItemCode();
            cmbItemID.setItems(FXCollections.observableArrayList(itemCode));
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    private void setCustomerNewValue(String customerID){

        try {
            Customer customer = customerService.search(customerID);
            txtCustomerName.setText(customer.getName());
            txtAddress.setText(customer.getAddress());
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    private void setItemNewValue(String itemCode){
        try {
            Item item = itemService.search(itemCode);
            txtDescription.setText(item.getDescription());
            txtStock.setText(String.valueOf(item.getQtyOnHand()));
            txtUnitPrice.setText(String.valueOf(item.getUnitPrice()));
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    private void calNetTotal(){
        Double netTotal = 0.0;

        for (CartTm cartTm : cartTms){
            netTotal+= cartTm.getTotal();
        }

        txtNetTotal.setText(netTotal.toString());
    }

    private void generateOrderID(){
        OrderService orderService = ServiceFactory.getInstance().getServiceType(ServiceType.ORDER);

        try {
            String orderId = orderService.generateNextOrderID();
            txtOrderId.setText(orderId);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }


    }


}
