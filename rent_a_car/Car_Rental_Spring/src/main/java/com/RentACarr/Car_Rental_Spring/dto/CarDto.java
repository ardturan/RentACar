package com.RentACarr.Car_Rental_Spring.dto;

import jakarta.persistence.Column;
import lombok.Data;
import org.hibernate.query.sqm.function.MultipatternSqmFunctionDescriptor;
import org.springframework.web.multipart.MultipartFile;

import java.util.Date;

@Data
public class CarDto {

    private Long id;

    private String brand;

    private String color;

    private String name;

    private String type;

    private String transmission;

    private String description;

    private Long price;

    private Date year;

    private MultipartFile image;

     private byte[] returnedImage;

}
