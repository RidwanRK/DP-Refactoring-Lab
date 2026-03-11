package edu.iutcs.cr.factories;

import edu.iutcs.cr.vehicles.Vehicle;
import java.util.Scanner;

public abstract class AbstractVehicleFactory implements VehicleFactory {

    protected abstract String getVehicleType();
    protected abstract String getAttributePrompt();
    protected abstract Object getAttributeValue(Scanner scanner);
    protected abstract Vehicle createConcreteVehicle(String regNum, String make, String model, int year, double price, Object attributeValue);

    @Override
    public Vehicle createVehicle(String regNum, String make, String model, int year, double price, Scanner scanner) {
        System.out.println("\n\nCreate new " + getVehicleType());
        System.out.print(getAttributePrompt());
        Object attributeValue = getAttributeValue(scanner);
        return createConcreteVehicle(regNum, make, model, year, price, attributeValue);
    }
}
