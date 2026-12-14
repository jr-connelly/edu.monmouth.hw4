package edu.monmouth.hw4;

import java.util.Comparator;

import edu.monmouth.vehicle.Boat;

/** Orders Boat objects descendingly (longest to shortest) by length only. */
public class BoatLength implements Comparator<Boat> {

	@Override
	public int compare(Boat boat1, Boat boat2) {
		System.out.println("BoatLength.compare() invoked: " + boat1 + " vs " + boat2);
		// Arguments reversed for descending order
		return Integer.compare(boat2.getBoatLength(), boat1.getBoatLength());
	}
}
