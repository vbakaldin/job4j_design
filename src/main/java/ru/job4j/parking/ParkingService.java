package ru.job4j.parking;

import java.util.Arrays;

public class ParkingService implements Parking {
    public Vehicle[] carPlaces;
    public Vehicle[] truckPlaces;

    public ParkingService(int carCount, int truckCount) {
        carPlaces = new Vehicle[carCount];
        truckPlaces = new Vehicle[truckCount];
    }

    @Override
    public boolean park(Vehicle vehicle) {
        int size = vehicle.getSize();
        if (size > 1 && place(truckPlaces, vehicle, 1)) {
            return true;
        }
        return place(carPlaces, vehicle, size);
    }

    private boolean place(Vehicle[] places, Vehicle vehicle, int required) {
        int freePlace = 0;
        for (int i = 0; i < places.length; i++) {
            if (places[i] == null) {
                freePlace++;
                if (freePlace == required) {
                    Arrays.fill(places, i + 1 - required, i + 1, vehicle);
                    return true;
                }
            } else {
                freePlace = 0;
            }
        }
        return false;
    }
}
