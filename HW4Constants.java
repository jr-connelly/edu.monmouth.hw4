package edu.monmouth.hw4;

/** Constants used by HW4. Not meant to be instantiated. */
public final class HW4Constants {

	// Private default constructor prevents instantiation
	private HW4Constants() {
	}

	// Command line arguments
	public static final int EXPECTED_ARGS = 1;
	public static final int PROPERTIES_ARG = 0;

	// Exit codes passed to System.exit()
	public static final int EXIT_BAD_USAGE = 1;
	public static final int EXIT_PROPERTIES_FAILED = 2;
	public static final int EXIT_DATA_FILE_FAILED = 3;

	// Property names in the properties file
	public static final String LOG_FILE_PROPERTY = "LogFileName";
	public static final String DATA_FILE_PROPERTY = "DataFileName";
	public static final String DELIMITER_PROPERTY = "Delimiter";
	public static final String STAGE_PROPERTY = "Stage";

	// Stage value that disables output redirection
	public static final String DEVELOPMENT_STAGE = "development";

	// Default used if the Delimiter property is missing
	public static final String DEFAULT_DELIMITER = ",";

	// Lines starting with this are comments in the data file
	public static final String COMMENT_PREFIX = "#";

	// Each data line: type, power source, size
	public static final int VEHICLE_FIELDS = 3;
	public static final int VEHICLE_TYPE_INDEX = 0;
	public static final int VEHICLE_POWER_INDEX = 1;
	public static final int VEHICLE_SIZE_INDEX = 2;

	// Vehicle type codes in the data file
	public static final String CAR_CODE = "c";
	public static final String BOAT_CODE = "b";
	public static final String SCOOTER_CODE = "d";
}
