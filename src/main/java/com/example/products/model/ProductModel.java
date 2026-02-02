package com.example.products.model;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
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
    @NotBlank(message="Name cannot be null!")
    private String name;
    @Max(value=10000, message="Maximum Value Reached")
    @Min(value=0, message="Minimum Value Reached")
    private int price;
    private String description;

}
