package edu.iutcs.cr.factories;

import edu.iutcs.cr.vehicles.Vehicle;
import java.util.Scanner;

public interface VehicleFactory {
    Vehicle createVehicle(String regNum, String make, String model, int year, double price, Scanner scanner);
}
