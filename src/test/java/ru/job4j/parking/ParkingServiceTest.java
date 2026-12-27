package ru.job4j.parking;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.*;

class ParkingServiceTest {

    @Test
    void whenTruckAndCarThenPlacesFree() {
        Parking parking = new ParkingService(2, 1);
        assertThat(parking.park(new Truck(2))).isTrue();
        assertThat(parking.park(new Car())).isTrue();
        assertThat(parking.park(new Car())).isTrue();
    }

    @Test
    void whenTruckAndCarThenCarNotFit() {
        Parking parking = new ParkingService(4, 1);
        assertThat(parking.park(new Truck(5))).isTrue();
        assertThat(parking.park(new Truck(3))).isTrue();
        assertThat(parking.park(new Car())).isTrue();
        assertThat(parking.park(new Car())).isFalse();
    }

    @Test
    void whenTwoTruckThenOneNotFit() {
        Parking parking = new ParkingService(2, 0);
        assertThat(parking.park(new Truck(3))).isFalse();
        assertThat(parking.park(new Truck(2))).isTrue();
    }
}
