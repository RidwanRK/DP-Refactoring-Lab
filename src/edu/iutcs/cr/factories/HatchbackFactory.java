package edu.iutcs.cr.factories;

import edu.iutcs.cr.vehicles.Hatchback;
import edu.iutcs.cr.vehicles.Vehicle;
import java.util.Scanner;

public class HatchbackFactory extends AbstractVehicleFactory {

    @Override
    protected String getVehicleType() {
        return "hatchback";
    }

    @Override
    protected String getAttributePrompt() {
        return "Is the hatchback compact? (true/false): ";
    }

    @Override
    protected Object getAttributeValue(Scanner scanner) {
        return scanner.nextBoolean();
    }

    @Override
    protected Vehicle createConcreteVehicle(String regNum, String make, String model, int year, double price, Object attributeValue) {
        return new Hatchback(regNum, make, model, year, price, (boolean) attributeValue);
    }
}
