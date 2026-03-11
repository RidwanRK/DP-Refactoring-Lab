package edu.iutcs.cr.factories;

import edu.iutcs.cr.vehicles.Bus;
import edu.iutcs.cr.vehicles.Vehicle;
import java.util.Scanner;

public class BusFactory extends AbstractVehicleFactory {

    @Override
    protected String getVehicleType() {
        return "bus";
    }

    @Override
    protected String getAttributePrompt() {
        return "Enter passenger capacity: ";
    }

    @Override
    protected Object getAttributeValue(Scanner scanner) {
        return scanner.nextInt();
    }

    @Override
    protected Vehicle createConcreteVehicle(String regNum, String make, String model, int year, double price, Object attributeValue) {
        return new Bus(regNum, make, model, year, price, (int) attributeValue);
    }
}
