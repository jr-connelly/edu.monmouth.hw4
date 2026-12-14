package edu.monmouth.hw4;

import java.util.Comparator;

import edu.monmouth.vehicle.Car;

/** Orders Car objects descendingly (largest to smallest) by engine size only. */
public class CarEngineSize implements Comparator<Car> {

	@Override
	public int compare(Car car1, Car car2) {
		System.out.println("CarEngineSize.compare() invoked: " + car1 + " vs " + car2);
		// Arguments reversed for descending order
		return Integer.compare(car2.getEngineSize(), car1.getEngineSize());
	}
}
