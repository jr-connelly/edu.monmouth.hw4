package edu.monmouth.hw4;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Properties;
import java.util.Set;
import java.util.TreeSet;
import java.util.regex.Pattern;

import edu.monmouth.vehicle.Boat;
import edu.monmouth.vehicle.BoatException;
import edu.monmouth.vehicle.Car;
import edu.monmouth.vehicle.CarException;
import edu.monmouth.vehicle.PowerTypes;
import edu.monmouth.vehicle.Scooter;
import edu.monmouth.vehicle.Vehicle;

public class HW4 {

	public static void main(String[] args) {
		// 1. Exactly one command line argument: the properties file
		if (args.length != HW4Constants.EXPECTED_ARGS) {
			System.err.println("Usage: java edu.monmouth.hw4.HW4 <propertiesFile>");
			System.exit(HW4Constants.EXIT_BAD_USAGE);
		}

		// 2. Load and list properties, redirect output unless in development
		Properties props = loadProperties(args[HW4Constants.PROPERTIES_ARG]);
		redirectOutput(props);

		// 3. equals(), compareTo() and hashCode() consistency
		System.out.println("===== equals() / compareTo() / hashCode() consistency =====");
		verifyConsistency();

		// 4. Data file name and delimiter
		String dataFile = props.getProperty(HW4Constants.DATA_FILE_PROPERTY);
		if (dataFile == null || dataFile.isEmpty()) {
			System.err.println("Property " + HW4Constants.DATA_FILE_PROPERTY + " is missing; cannot continue");
			System.exit(HW4Constants.EXIT_PROPERTIES_FAILED);
		}
		String delimiter = props.getProperty(HW4Constants.DELIMITER_PROPERTY);
		if (delimiter == null || delimiter.isEmpty()) {
			System.err.println("Property " + HW4Constants.DELIMITER_PROPERTY + " not found; using default \""
					+ HW4Constants.DEFAULT_DELIMITER + "\"");
			delimiter = HW4Constants.DEFAULT_DELIMITER;
		}
		System.out.println();
		System.out.println("Data file: " + dataFile + ", delimiter: \"" + delimiter + "\"");

		// 5. Read the data file and populate one TreeSet per concrete class
		System.out.println();
		System.out.println("===== Reading data file " + dataFile + " =====");
		List<Vehicle> vehicles = new ArrayList<>();
		try {
			vehicles = readVehicles(dataFile, delimiter);
		} catch (IOException e) {
			System.err.println("Cannot read data file " + dataFile + ": " + e.getMessage());
			System.exit(HW4Constants.EXIT_DATA_FILE_FAILED);
		}

		TreeSet<Boat> boats = new TreeSet<>();
		Set<Car> cars = new TreeSet<>();
		Set<Scooter> scooters = new TreeSet<>();
		System.out.println();
		System.out.println("===== Populating TreeSets (natural ordering via compareTo()) =====");
		populate(vehicles, boats, cars, scooters);

		// 6. Print the naturally ordered TreeSets
		System.out.println();
		printSet("Boat TreeSet (ascending by length, then powerSource)", boats);
		printSet("Car TreeSet (ascending by engineSize, then powerSource)", cars);
		printSet("Scooter TreeSet (ascending by energy, then powerSource)", scooters);

		// 7-10. Cars ordered descendingly by engine size only
		System.out.println();
		System.out.println("===== Populating TreeSet with CarEngineSize Comparator =====");
		Set<Car> treeCarEngineSize = new TreeSet<Car>(new CarEngineSize());
		populate(vehicles, null, treeCarEngineSize, null);
		printSet("Car TreeSet (descending by engineSize only)", treeCarEngineSize);

		// 11-14. Boats ordered descendingly by length only
		System.out.println();
		System.out.println("===== Populating TreeSet with BoatLength Comparator =====");
		Set<Boat> treeBoatLength = new TreeSet<Boat>(new BoatLength());
		populate(vehicles, treeBoatLength, null, null);
		printSet("Boat TreeSet (descending by length only)", treeBoatLength);

		// 15. Scooters (custom class) ordered descendingly by energy only
		System.out.println();
		System.out.println("===== Populating TreeSet with ScooterEnergy Comparator =====");
		Set<Scooter> treeScooterEnergy = new TreeSet<Scooter>(new ScooterEnergy());
		populate(vehicles, null, null, treeScooterEnergy);
		printSet("Scooter TreeSet (descending by energy only)", treeScooterEnergy);

		System.out.println();
		System.out.println("Assignment 4 - In Class Part 2:");
		priorityQueuePart2(boats);
	}

	// PriorityQueue built from the Boat TreeSet
	private static void priorityQueuePart2(TreeSet<Boat> boats) {
	// 4
	PriorityQueue<Boat> boatQueue = new PriorityQueue<Boat>(boats);
		System.out.println("PriorityQueue created from Boat TreeSet, size " + boatQueue.size());
		// 5-6
		Boat inQueue;
		Boat notInQueue;
		try {
			inQueue = new Boat(HW4Constants.PQ_IN_BOAT_POWER, HW4Constants.PQ_IN_BOAT_LENGTH);
			notInQueue = new Boat(HW4Constants.PQ_NOT_IN_BOAT_POWER, HW4Constants.PQ_NOT_IN_BOAT_LENGTH);
		}
		catch (BoatException e) {
			System.err.println("Could not create Boat for contains() test: " + e.getMessage());
			return;
		}

		// 7
		System.out.println("boatQueue.contains(" + inQueue + ") " + boatQueue.contains(inQueue));
		System.out.println("boatQueue.contains(" + notInQueue + ") " + boatQueue.contains(notInQueue));
		// 8
		System.out.println();
		System.out.println("----- Polling PriorityQueue until empty -----");
		while (!boatQueue.isEmpty()) {
			Boat head = boatQueue.poll();
			System.out.println("poll() -> " + head);
		}
		System.out.println("boatQueue.isEmpty() -> " + boatQueue.isEmpty());
	}

	// Loads the properties file and lists every property and value
	private static Properties loadProperties(String propertiesFile) {
		Properties props = new Properties();
		try (FileReader reader = new FileReader(propertiesFile)) {
			props.load(reader);
		} catch (IOException e) {
			System.err.println("Cannot read properties file " + propertiesFile + ": " + e.getMessage());
			System.exit(HW4Constants.EXIT_PROPERTIES_FAILED);
		}
		props.list(System.out);
		return props;
	}

	// Redirects STDOUT and STDERR to LogFileName unless Stage is "development"
	private static void redirectOutput(Properties props) {
		String stage = props.getProperty(HW4Constants.STAGE_PROPERTY);
		if (HW4Constants.DEVELOPMENT_STAGE.equalsIgnoreCase(stage)) {
			System.out.println("Stage is " + stage + "; output is not redirected");
			System.out.println();
			return;
		}

		String logFile = props.getProperty(HW4Constants.LOG_FILE_PROPERTY);
		if (logFile == null || logFile.isEmpty()) {
			System.err.println("Property " + HW4Constants.LOG_FILE_PROPERTY
					+ " not found; output stays on the console");
			return;
		}
		try {
			PrintStream ps = new PrintStream(new FileOutputStream(logFile), true);
			System.setOut(ps);
			System.setErr(ps);
		} catch (FileNotFoundException | SecurityException e) {
			System.err.println("Cannot redirect output to " + logFile + ": " + e.getMessage()
					+ "; output stays on the console");
			return;
		}

		// List again so the log file shows the properties too
		System.out.println("Properties");
		props.list(System.out);
		System.out.println();
	}

	// Shows equals(), compareTo() and hashCode() agree for Boat, Car and Scooter
	private static void verifyConsistency() {
		try {
			checkPair("Car (equivalent)", new Car(PowerTypes.GASOLINE, 4), new Car(PowerTypes.GASOLINE, 4));
			checkPair("Car (same engineSize, different power)", new Car(PowerTypes.GASOLINE, 4),
					new Car(PowerTypes.FUELOIL, 4));
			checkPair("Car (different engineSize)", new Car(PowerTypes.GASOLINE, 4), new Car(PowerTypes.GASOLINE, 6));
			checkPair("Boat (equivalent)", new Boat(PowerTypes.ELECTRICITY, 42), new Boat(PowerTypes.ELECTRICITY, 42));
			checkPair("Boat (same length, different power)", new Boat(PowerTypes.ELECTRICITY, 300),
					new Boat(PowerTypes.FUELOIL, 300));
			checkPair("Boat (different length)", new Boat(PowerTypes.GASOLINE, 100), new Boat(PowerTypes.GASOLINE, 42));
			checkPair("Scooter (equivalent)", new Scooter(10, PowerTypes.ELECTRICITY),
					new Scooter(10, PowerTypes.ELECTRICITY));
			checkPair("Scooter (same energy, different power)", new Scooter(10, PowerTypes.ELECTRICITY),
					new Scooter(10, PowerTypes.GASOLINE));
			checkPair("Scooter (different energy)", new Scooter(10, PowerTypes.ELECTRICITY),
					new Scooter(25, PowerTypes.ELECTRICITY));
		} catch (CarException | BoatException e) {
			System.err.println("Could not create object for consistency test: " + e.getMessage());
		}
	}

	// Prints equals(), compareTo() and hashCode() results for 2 objects of the same type
	private static <T extends Comparable<T>> void checkPair(String label, T a, T b) {
		System.out.println(label + ":");
		System.out.println("  a = " + a + ", hashCode = " + a.hashCode());
		System.out.println("  b = " + b + ", hashCode = " + b.hashCode());
		boolean equal = a.equals(b);
		int cmp = a.compareTo(b);
		boolean sameHash = a.hashCode() == b.hashCode();
		System.out.println("  a.equals(b) -> " + equal + ", a.compareTo(b) -> " + cmp
				+ ", same hashCode -> " + sameHash);
		boolean consistent = (equal == (cmp == 0)) && (!equal || sameHash);
		System.out.println("  consistent -> " + consistent);
	}

	// Reads each line of the data file; valid lines become a Vehicle
	private static List<Vehicle> readVehicles(String fileName, String delimiter) throws IOException {
		List<Vehicle> vehicles = new ArrayList<>();
		String separator = Pattern.quote(delimiter);
		try (BufferedReader in = new BufferedReader(new FileReader(fileName))) {
			String line;
			int lineNumber = 0;
			while ((line = in.readLine()) != null) {
				lineNumber++;
				if (line.trim().isEmpty()) {
					System.err.println("Line " + lineNumber + " discarded: blank line");
					continue;
				}
				if (line.trim().startsWith(HW4Constants.COMMENT_PREFIX)) {
					System.out.println("Line " + lineNumber + " skipped: comment");
					continue;
				}
				try {
					Vehicle vehicle = parseVehicle(line.split(separator, -1));
					vehicles.add(vehicle);
					System.out.println("Line " + lineNumber + " created: " + vehicle);
				} catch (CarException | BoatException | IllegalArgumentException e) {
					System.err.println("Line " + lineNumber + " [" + line + "] discarded: " + e.getMessage());
				}
			}
		}
		return vehicles;
	}

	// Builds a Car, Boat or Scooter from "type,power,size"
	private static Vehicle parseVehicle(String[] f) throws CarException, BoatException {
		if (f.length != HW4Constants.VEHICLE_FIELDS) {
			throw new IllegalArgumentException(
					"vehicle needs " + HW4Constants.VEHICLE_FIELDS + " fields but found " + f.length);
		}
		String type = f[HW4Constants.VEHICLE_TYPE_INDEX].trim();
		String powerText = f[HW4Constants.VEHICLE_POWER_INDEX].trim();
		String sizeText = f[HW4Constants.VEHICLE_SIZE_INDEX].trim();

		PowerTypes power;
		try {
			power = PowerTypes.valueOf(powerText);
		} catch (IllegalArgumentException e) {
			throw new IllegalArgumentException("unknown power type '" + powerText + "'");
		}
		int size;
		try {
			size = Integer.parseInt(sizeText);
		} catch (NumberFormatException e) {
			throw new IllegalArgumentException("size '" + sizeText + "' is not an integer");
		}
		switch (type) {
		case HW4Constants.CAR_CODE:
			return new Car(power, size);
		case HW4Constants.BOAT_CODE:
			return new Boat(power, size);
		case HW4Constants.SCOOTER_CODE:
			return new Scooter(size, power);
		default:
			throw new IllegalArgumentException("unknown vehicle type '" + type + "'");
		}
	}

	// Adds each vehicle to the set for its class; a null set means that class is skipped
	private static void populate(List<Vehicle> vehicles, Set<Boat> boats, Set<Car> cars, Set<Scooter> scooters) {
		for (Vehicle v : vehicles) {
			boolean added;
			if (v instanceof Boat && boats != null) {
				added = boats.add((Boat) v);
			} else if (v instanceof Car && cars != null) {
				added = cars.add((Car) v);
			} else if (v instanceof Scooter && scooters != null) {
				added = scooters.add((Scooter) v);
			} else {
				continue;
			}
			System.out.println("add(" + v + ") -> " + (added ? "added" : "not added (duplicate)"));
		}
	}

	// Prints a set's size and every element in iteration order
	private static void printSet(String title, Set<? extends Vehicle> set) {
		System.out.println();
		System.out.println(title + ", size " + set.size());
		for (Vehicle v : set) {
			System.out.println("  " + v);
		}
	}
}
