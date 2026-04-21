package com.example.carmanagement.service;

import com.example.carmanagement.dto.CarRequest;
import com.example.carmanagement.model.Car;
import org.springframework.stereotype.Service;

import jakarta.annotation.PostConstruct;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class CarService {

    private final List<Car> cars = new CopyOnWriteArrayList<>();
    private final AtomicLong idGenerator = new AtomicLong(0);

    @PostConstruct
    public void init() {
        create(new CarRequestBuilder("Toyota", "Corolla", 2021, "粤A12345", "可用").build());
        create(new CarRequestBuilder("Tesla", "Model 3", 2023, "沪B99887", "维修中").build());
    }

    public List<Car> findAll() {
        return new ArrayList<>(cars);
    }

    public List<Car> search(String keyword, String status) {
        return cars.stream()
                .filter(car -> {
                    boolean matchKeyword = true;
                    if (keyword != null && !keyword.trim().isEmpty()) {
                        String lowerKeyword = keyword.toLowerCase().trim();
                        matchKeyword = car.getBrand().toLowerCase().contains(lowerKeyword)
                                || car.getModel().toLowerCase().contains(lowerKeyword)
                                || car.getPlateNumber().toLowerCase().contains(lowerKeyword);
                    }
                    boolean matchStatus = true;
                    if (status != null && !status.trim().isEmpty()) {
                        matchStatus = car.getStatus().equals(status);
                    }
                    return matchKeyword && matchStatus;
                })
                .toList();
    }

    public Optional<Car> findById(Long id) {
        return cars.stream().filter(car -> car.getId().equals(id)).findFirst();
    }

    public Car create(CarRequest request) {
        Long id = idGenerator.incrementAndGet();
        Car car = new Car(id, request.getBrand(), request.getModel(), request.getYear(), request.getPlateNumber(), request.getStatus());
        cars.add(car);
        return car;
    }

    public Optional<Car> update(Long id, CarRequest request) {
        Optional<Car> optionalCar = findById(id);
        optionalCar.ifPresent(car -> {
            car.setBrand(request.getBrand());
            car.setModel(request.getModel());
            car.setYear(request.getYear());
            car.setPlateNumber(request.getPlateNumber());
            car.setStatus(request.getStatus());
        });
        return optionalCar;
    }

    public boolean delete(Long id) {
        return cars.removeIf(car -> car.getId().equals(id));
    }

    private static class CarRequestBuilder {
        private final CarRequest request = new CarRequest();

        private CarRequestBuilder(String brand, String model, Integer year, String plateNumber, String status) {
            request.setBrand(brand);
            request.setModel(model);
            request.setYear(year);
            request.setPlateNumber(plateNumber);
            request.setStatus(status);
        }

        private CarRequest build() {
            return request;
        }
    }
}
