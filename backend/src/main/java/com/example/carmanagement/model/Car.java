package com.example.carmanagement.model;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class Car {

    private Long id;

    @NotBlank(message = "品牌不能为空")
    private String brand;

    @NotBlank(message = "车型不能为空")
    private String model;

    @NotNull(message = "年份不能为空")
    @Min(value = 1886, message = "年份不合法")
    private Integer year;

    @NotBlank(message = "车牌号不能为空")
    private String plateNumber;

    @NotBlank(message = "状态不能为空")
    private String status;

    public Car() {
    }

    public Car(Long id, String brand, String model, Integer year, String plateNumber, String status) {
        this.id = id;
        this.brand = brand;
        this.model = model;
        this.year = year;
        this.plateNumber = plateNumber;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public Integer getYear() {
        return year;
    }

    public void setYear(Integer year) {
        this.year = year;
    }

    public String getPlateNumber() {
        return plateNumber;
    }

    public void setPlateNumber(String plateNumber) {
        this.plateNumber = plateNumber;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
