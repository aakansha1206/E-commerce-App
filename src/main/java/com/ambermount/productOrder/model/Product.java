package com.ambermount.productOrder.model;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.math.BigDecimal;

//1. Add Database name

@Document(collection= "product")

//2. Add Lombok Annotations

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
// This is for Table structure (DB)
//ideally this shoudld not be same as dto because it can risk future to expose
public class Product {
//3. Add primary Key
    @Id
    private String productId;
    private String productName;
    private String productDesc;
    private BigDecimal productPrice;
}
//4. Make the interface for Repository
