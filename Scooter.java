package edu.monmouth.vehicle;

public class Scooter implements Vehicle, Comparable<Scooter> {
	
private int energy;
private PowerTypes powerSource;

public Scooter(int energy, PowerTypes powerSource) {
	setEnergy(energy);
	setPowerSource(powerSource);
}


public int getEnergy() {
	return energy;
}

public PowerTypes getPowerSource() {
	return powerSource;
}


public void setEnergy(int energy) {
	this.energy = energy;
}

public void setPowerSource(PowerTypes powerSource) {
	this.powerSource = powerSource;
}

@Override
public void go() {
	System.out.println("Schwoosh!");
}
@Override
public void stop() {
	System.out.println("Brake!");
}
@Override
public PowerTypes powerBy() {
	return powerSource;
}
@Override
public String toString() {
	return "Scooter [energy=" + energy + ", powerSource=" + powerSource + "]";
}

	@Override
	public boolean equals(Object obj) {
		if (this == obj) {
			return true;
		}
		if (obj == null || getClass() != obj.getClass()) {
			return false;
		}
		Scooter other = (Scooter) obj;
		return energy == other.energy && powerSource == other.powerSource;
	}

	// Custom hash using the prime 31 over all attributes (no Objects.hash)
	@Override
	public int hashCode() {
		int result = 17;
		result = 31 * result + energy;
		result = 31 * result + (powerSource != null ? powerSource.ordinal() + 1 : 0);
		return result;
	}

	// Natural ordering: first by energy, then by powerSource (enum order).
	// Consistent with equals(): compareTo() returns 0 only when equals() is true.
	@Override
	public int compareTo(Scooter other) {
		System.out.println("Scooter.compareTo() invoked: " + this + " vs " + other);
		int result = Integer.compare(energy, other.energy);
		if (result != 0) {
			return result;
		}
		return powerSource.compareTo(other.powerSource);
	}
}
