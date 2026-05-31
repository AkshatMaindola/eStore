package com.ecommerce.eStore.modules;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Date;


import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity

public class Product {

    @Id
    private int id;
    private String name;
    private String description;
    private String brand;
    private BigDecimal price;
    private String category;
    private String subCategory;

    // @JsonFormat(shape = JsonFormat.Shape.STRING , pattern = "dd-MM-yyyy")

    private Date releaseDate;
    private Boolean productAvailable;
    private BigInteger stockQuantity;

    // Image
    private String imageName;
    private String imageType;
    @Lob
    private byte[] imageData;
    
}
