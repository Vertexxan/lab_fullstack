package com.example.demo.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public class CarDTO {
    private Long id;

    @NotBlank(message = "Brand required")
    private String brand;

    @NotBlank(message = "Model required")
    private String model;

    @Min(value = 1900, message = "Year must be >=1900")
    private int year;

    private Long ownerId;

    public CarDTO() {}
    public CarDTO(Long id, String brand, String model, int year, Long ownerId) {
        this.id = id; this.brand = brand; this.model = model; this.year = year; this.ownerId = ownerId;
    }

    // getters
    public Long getId() { return id; }
    public String getBrand() { return brand; }
    public String getModel() { return model; }
    public int getYear() { return year; }
    public Long getOwnerId() { return ownerId; }
}
