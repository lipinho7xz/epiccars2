package com.epiccars.controllers;

import com.epiccars.models.Car;
import com.epiccars.repositories.CarRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/cars")
public class CarController {

    private final CarRepository carRepository;

    public CarController(CarRepository carRepository) {
        this.carRepository = carRepository;
    }

    
    @GetMapping
    public String listCars(Model model) {
        model.addAttribute("cars", carRepository.findAll());
        return "cars"; 
    }

    
    @GetMapping("/create")
    public String createCarForm(Model model) {
        model.addAttribute("car", new Car());
        return "create-car"; 
    }

    
    @PostMapping("/create")
    public String saveCar(@ModelAttribute Car car) {
        carRepository.save(car);
        return "redirect:/cars";
    }

    
    @GetMapping("/{id}")
    public String carDetails(@PathVariable Long id, Model model) {
        Car car = carRepository.findById(id).orElse(null);
        if (car == null) {
            return "redirect:/cars";
        }
        model.addAttribute("car", car);
        return "car-details"; 
    }
}
