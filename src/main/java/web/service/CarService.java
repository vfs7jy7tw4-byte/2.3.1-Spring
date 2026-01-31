package web.service;

import web.model.Car;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CarService {
private final List<Car> cars = new ArrayList<>();
public CarService() {
    cars.add(new Car("Toyota", "Camry", "Black"));
    cars.add(new Car("Honda", "Civic", "White"));
    cars.add(new Car("Ford", "Mustang", "Red"));
    cars.add(new Car("BMW", "X5", "Gray"));
    cars.add(new Car("Audi", "A6", "Blue"));
}
public List<Car> getCars(int count) {
    if (count > cars.size()) {
        return cars;
    }
    return cars.subList(0, count);
}
}
