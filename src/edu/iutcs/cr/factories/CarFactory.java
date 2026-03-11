package edu.iutcs.cr.factories;

import edu.iutcs.cr.vehicles.Car;
import edu.iutcs.cr.vehicles.Vehicle;
import java.util.Scanner;

public class CarFactory extends AbstractVehicleFactory {

    @Override
    protected String getVehicleType() {
        return "car";
    }

    @Override
    protected String getAttributePrompt() {
        return "Enter seating capacity: ";
    }

    @Override
    protected Object getAttributeValue(Scanner scanner) {
        return scanner.nextInt();
    }

    @Override
    protected Vehicle createConcreteVehicle(String regNum, String make, String model, int year, double price, Object attributeValue) {
        return new Car(regNum, make, model, year, price, (int) attributeValue);
    }
}
