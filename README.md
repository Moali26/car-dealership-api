
# Car Dealership API

## Project Description

The Car Dealership API is a RESTful API that allows users to
search, add, update, and delete vehicles from a MySQL database.
The project uses Spring Boot and follows a layered architecture
with entities, repositories, services, and controllers.

## Technologies Used

- Java
- Spring Boot
- Spring Data JPA
- MySQL
- Maven
- Lombok
- Insomnia

## Features

- Display all vehicles
- Find a vehicle by VIN
- Search vehicles by price range
- Search vehicles by make and model
- Search vehicles by year range
- Search vehicles by color
- Search vehicles by mileage range
- Search vehicles by type
- Add a new vehicle
- Update an existing vehicle
- Delete a vehicle

## Interesting Piece of Code

```java
public Vehicle getVehicleByVin(String vin) {
    return vehicleRepository.findById(vin).orElse(null);
}
```

I found this piece of code interesting because Spring Data JPA
allows me to retrieve a vehicle from the database using its VIN
without having to manually write a SQL query. This helped me
understand how Java applications communicate with databases
using repositories.

## Screenshots

### Get All Vehicles

![Get All Vehicles](screenshots/get-vehicles.png)

### Add a Vehicle

![Add a Vehicle](screenshots/add-vehicle.png)

## Author

Mohamed Mohamed
