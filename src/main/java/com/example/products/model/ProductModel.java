package com.example.products.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;


@Data
@AllArgsConstructor
@NoArgsConstructor //optional
@Document(collection = "products")
public class ProductModel {

    @Id
    private String id;

    private String name;
    private int price;
    private String description;

}
