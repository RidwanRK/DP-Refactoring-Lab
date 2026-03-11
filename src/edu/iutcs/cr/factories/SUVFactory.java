package edu.iutcs.cr.factories;

import edu.iutcs.cr.vehicles.SUV;
import edu.iutcs.cr.vehicles.Vehicle;
import java.util.Scanner;

public class SUVFactory extends AbstractVehicleFactory {

    @Override
    protected String getVehicleType() {
        return "SUV";
    }

    @Override
    protected String getAttributePrompt() {
        return "Is the SUV for off-road use? (true/false): ";
    }

    @Override
    protected Object getAttributeValue(Scanner scanner) {
        return scanner.nextBoolean();
    }

    @Override
    protected Vehicle createConcreteVehicle(String regNum, String make, String model, int year, double price, Object attributeValue) {
        return new SUV(regNum, make, model, year, price, (boolean) attributeValue);
    }
}
