package com.example.dealership_api.controllers;

import com.example.dealership_api.entities.Vehicle;
import com.example.dealership_api.services.VehicleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/vehicles")
public class VehiclesController {

    @Autowired
    private VehicleService vehicleService;

    @GetMapping
    public List<Vehicle> getAllVehicles() {
        return vehicleService.getAllVehicles();
    }

    @GetMapping("/{vin}")
    public ResponseEntity<Vehicle> getVehicleByVin(@PathVariable String vin) {

        Vehicle vehicle = vehicleService.getVehicleByVin(vin);

        if (vehicle == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(vehicle);
    }

    @GetMapping("/price/{minPrice}/{maxPrice}")
    public List<Vehicle> getVehiclesByPrice(
            @PathVariable double minPrice,
            @PathVariable double maxPrice) {

        return vehicleService.getVehiclesByPrice(minPrice, maxPrice);
    }

    @GetMapping("/make/{make}")
    public List<Vehicle> getVehiclesByMake(@PathVariable String make) {
        return vehicleService.getVehiclesByMake(make);
    }

    @GetMapping("/model/{model}")
    public List<Vehicle> getVehiclesByModel(@PathVariable String model) {
        return vehicleService.getVehiclesByModel(model);
    }

    @GetMapping("/year/{minYear}/{maxYear}")
    public List<Vehicle> getVehiclesByYear(
            @PathVariable int minYear,
            @PathVariable int maxYear) {

        return vehicleService.getVehiclesByYear(minYear, maxYear);
    }

    @GetMapping("/color/{color}")
    public List<Vehicle> getVehiclesByColor(@PathVariable String color) {
        return vehicleService.getVehiclesByColor(color);
    }

    @GetMapping("/mileage/{minMiles}/{maxMiles}")
    public List<Vehicle> getVehiclesByMileage(
            @PathVariable int minMiles,
            @PathVariable int maxMiles) {

        return vehicleService.getVehiclesByMileage(minMiles, maxMiles);
    }

    @GetMapping("/type/{type}")
    public List<Vehicle> getVehiclesByType(@PathVariable String type) {
        return vehicleService.getVehiclesByType(type);
    }

    @PostMapping
    public ResponseEntity<Vehicle> addVehicle(@RequestBody Vehicle vehicle) {

        if (vehicle.getVin() == null || vehicle.getVin().isEmpty()) {
            return ResponseEntity.badRequest().build();
        }

        if (vehicleService.getVehicleByVin(vehicle.getVin()) != null) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }

        Vehicle newVehicle = vehicleService.addVehicle(vehicle);

        return ResponseEntity.status(HttpStatus.CREATED).body(newVehicle);
    }

    @PutMapping("/{vin}")
    public ResponseEntity<Vehicle> updateVehicle(
            @PathVariable String vin,
            @RequestBody Vehicle vehicle) {

        Vehicle updatedVehicle = vehicleService.updateVehicle(vin, vehicle);

        if (updatedVehicle == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(updatedVehicle);
    }

    @DeleteMapping("/{vin}")
    public ResponseEntity<Void> deleteVehicle(@PathVariable String vin) {

        boolean deleted = vehicleService.deleteVehicle(vin);

        if (!deleted) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.noContent().build();
    }
}