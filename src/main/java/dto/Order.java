package dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor

public class Order {
    private String id;
    private String date;
    private String customerId;
    private List<OrderDetails> orderDetails;
}
