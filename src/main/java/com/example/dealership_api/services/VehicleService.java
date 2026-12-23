package com.example.dealership_api.services;

import com.example.dealership_api.entities.Vehicle;
import com.example.dealership_api.repositories.VehicleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class VehicleService {

    @Autowired
    private VehicleRepository vehicleRepository;

    public List<Vehicle> getAllVehicles() {
        return vehicleRepository.findAll();
    }

    public Vehicle getVehicleByVin(String vin) {
        return vehicleRepository.findById(vin).orElse(null);
    }

    public List<Vehicle> getVehiclesByPrice(double minPrice, double maxPrice) {

        List<Vehicle> results = new ArrayList<>();

        for (Vehicle vehicle : getAllVehicles()) {
            if (vehicle.getPrice() >= minPrice
                    && vehicle.getPrice() <= maxPrice) {
                results.add(vehicle);
            }
        }

        return results;
    }

    public List<Vehicle> getVehiclesByMake(String make) {

        List<Vehicle> results = new ArrayList<>();

        for (Vehicle vehicle : getAllVehicles()) {
            if (vehicle.getMake().equalsIgnoreCase(make)) {
                results.add(vehicle);
            }
        }

        return results;
    }

    public List<Vehicle> getVehiclesByModel(String model) {

        List<Vehicle> results = new ArrayList<>();

        for (Vehicle vehicle : getAllVehicles()) {
            if (vehicle.getModel().equalsIgnoreCase(model)) {
                results.add(vehicle);
            }
        }

        return results;
    }

    public List<Vehicle> getVehiclesByYear(int minYear, int maxYear) {

        List<Vehicle> results = new ArrayList<>();

        for (Vehicle vehicle : getAllVehicles()) {
            if (vehicle.getYear() >= minYear
                    && vehicle.getYear() <= maxYear) {
                results.add(vehicle);
            }
        }

        return results;
    }

    public List<Vehicle> getVehiclesByColor(String color) {

        List<Vehicle> results = new ArrayList<>();

        for (Vehicle vehicle : getAllVehicles()) {
            if (vehicle.getColor().equalsIgnoreCase(color)) {
                results.add(vehicle);
            }
        }

        return results;
    }

    public List<Vehicle> getVehiclesByMileage(int minMiles, int maxMiles) {

        List<Vehicle> results = new ArrayList<>();

        for (Vehicle vehicle : getAllVehicles()) {
            if (vehicle.getOdometer() >= minMiles
                    && vehicle.getOdometer() <= maxMiles) {
                results.add(vehicle);
            }
        }

        return results;
    }

    public List<Vehicle> getVehiclesByType(String type) {

        List<Vehicle> results = new ArrayList<>();

        for (Vehicle vehicle : getAllVehicles()) {
            if (vehicle.getVehicleType().equalsIgnoreCase(type)) {
                results.add(vehicle);
            }
        }

        return results;
    }

    public Vehicle addVehicle(Vehicle vehicle) {
        return vehicleRepository.save(vehicle);
    }

    public Vehicle updateVehicle(String vin, Vehicle vehicle) {

        Vehicle existingVehicle = getVehicleByVin(vin);

        if (existingVehicle == null) {
            return null;
        }

        existingVehicle.setYear(vehicle.getYear());
        existingVehicle.setMake(vehicle.getMake());
        existingVehicle.setModel(vehicle.getModel());
        existingVehicle.setVehicleType(vehicle.getVehicleType());
        existingVehicle.setColor(vehicle.getColor());
        existingVehicle.setOdometer(vehicle.getOdometer());
        existingVehicle.setPrice(vehicle.getPrice());

        return vehicleRepository.save(existingVehicle);
    }

    public boolean deleteVehicle(String vin) {

        Vehicle vehicle = getVehicleByVin(vin);

        if (vehicle == null) {
            return false;
        }

        vehicleRepository.deleteById(vin);

        return true;
    }
}