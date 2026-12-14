package edu.monmouth.hw4;

import java.util.Comparator;

import edu.monmouth.vehicle.Scooter;

/** Orders Scooter objects (the custom Vehicle) descendingly by energy only. */
public class ScooterEnergy implements Comparator<Scooter> {

	@Override
	public int compare(Scooter scooter1, Scooter scooter2) {
		System.out.println("ScooterEnergy.compare() invoked: " + scooter1 + " vs " + scooter2);
		// Arguments reversed for descending order
		return Integer.compare(scooter2.getEnergy(), scooter1.getEnergy());
	}
}
