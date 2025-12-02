package com.epiccars.services;

import com.epiccars.models.Car;
import com.epiccars.repositories.CarRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CarService {

    @Autowired
    private CarRepository repository;

    public List<Car> findAll() {
        return repository.findAll();
    }

    public Car findById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Car save(Car car) {
        return repository.save(car);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
