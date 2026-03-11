package edu.iutcs.cr.factories;

import edu.iutcs.cr.vehicles.Sedan;
import edu.iutcs.cr.vehicles.Vehicle;
import java.util.Scanner;

public class SedanFactory extends AbstractVehicleFactory {

    @Override
    protected String getVehicleType() {
        return "sedan";
    }

    @Override
    protected String getAttributePrompt() {
        return "Does the sedan have a sunroof? (true/false): ";
    }

    @Override
    protected Object getAttributeValue(Scanner scanner) {
        return scanner.nextBoolean();
    }

    @Override
    protected Vehicle createConcreteVehicle(String regNum, String make, String model, int year, double price, Object attributeValue) {
        return new Sedan(regNum, make, model, year, price, (boolean) attributeValue);
    }
}
