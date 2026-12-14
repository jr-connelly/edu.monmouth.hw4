package edu.monmouth.vehicle;

public class Boat implements Vehicle, Comparable<Boat> {
	private int boatLength;
	private PowerTypes powerSource;

	public Boat(int boatLength) throws BoatException {
		this(VehicleConstants.DEFAULTBOATPOWER, boatLength);
	}

	public Boat(PowerTypes powerSource, int boatLength) throws BoatException {
		setPowerSource(powerSource);
		setBoatLength(boatLength);
	}

	public int getBoatLength() {
		return boatLength;
	}

	public void setBoatLength(int boatLength) throws BoatException {
		if (boatLength < VehicleConstants.MINBOATLENGTH || boatLength > VehicleConstants.MAXBOATLENGTH) {
			throw new BoatException(VehicleConstants.BOATLENGTHMSG + boatLength + " (must be between "
					+ VehicleConstants.MINBOATLENGTH + " and " + VehicleConstants.MAXBOATLENGTH + ")");
		}
		this.boatLength = boatLength;
	}

	public void setPowerSource(PowerTypes powerSource) throws BoatException {
		if (powerSource == null) {
			throw new BoatException(VehicleConstants.NULLPOWERMSG);
		}
		this.powerSource = powerSource;
	}

	public PowerTypes getPowerSource() {
		return powerSource;
	}

	@Override
	public void go() {
		System.out.println("Boat is going");
	}

	@Override
	public void stop() {
		System.out.println("Boat has stopped");
	}

	@Override
	public PowerTypes powerBy() {
		return powerSource;
	}

	@Override
	public String toString() {
		return "Boat [boatLength=" + boatLength + ", powerSource=" + powerSource + "]";
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj) {
			return true;
		}
		if (obj == null || getClass() != obj.getClass()) {
			return false;
		}
		Boat other = (Boat) obj;
		return boatLength == other.boatLength && powerSource == other.powerSource;
	}

	// Custom hash using the prime 31 over all attributes (no Objects.hash)
	@Override
	public int hashCode() {
		int result = 17;
		result = 31 * result + boatLength;
		result = 31 * result + (powerSource != null ? powerSource.ordinal() + 1 : 0);
		return result;
	}

	// Natural ordering: first by length, then by powerSource (enum order).
	// Consistent with equals(): compareTo() returns 0 only when equals() is true.
	@Override
	public int compareTo(Boat other) {
		System.out.println("Boat.compareTo() invoked: " + this + " vs " + other);
		int result = Integer.compare(boatLength, other.boatLength);
		if (result != 0) {
			return result;
		}
		return powerSource.compareTo(other.powerSource);
	}
}
