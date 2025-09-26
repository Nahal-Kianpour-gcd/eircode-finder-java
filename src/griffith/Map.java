/* Student name:Nahal Kianpour Lirharani
 * Student number:3124767
 *Date of submission: 19/10/2024
 */

package griffith;

import java.util.ArrayList;
import java.util.Scanner;

public class Map {
	private static final double EARTH_RADIUS_KM = 6371.0;

	// Method for calculating the distance between two coordinates using the
	// Location objects
	public static double distance(Location first, Location second) {
		double dLat = Math.toRadians(second.getLatitude() - first.getLatitude());
		double dLon = Math.toRadians(second.getLongitude() - first.getLongitude());
		double lat1 = Math.toRadians(first.getLatitude());
		double lat2 = Math.toRadians(second.getLatitude());

		double a = Math.pow(Math.sin(dLat / 2), 2) + Math.cos(lat1) * Math.cos(lat2) * Math.pow(Math.sin(dLon / 2), 2);
		double c = 2 * Math.asin(Math.sqrt(a));

		return EARTH_RADIUS_KM * c;
	}

	// Main method which contains a menu for user
	public static void main(String[] args) {
		// Creating a list of sample buildings
		ArrayList<ResidentialBuilding> residentialBuildings = new ArrayList<>();
		ArrayList<CommercialBuilding> commercialBuildings = new ArrayList<>();

		// Residential Buildings (Housing Estates)
		residentialBuildings.add(new ResidentialBuilding(
				new Address(new Location(53.3478, -6.2597), "D02X285", "Griffith Campus", "Dublin 08"), 1));
		residentialBuildings.add(new ResidentialBuilding(
				new Address(new Location(53.3083, -6.2242), "D04V1W8", "Merville Residence", "UCD Campus"), 2));
		residentialBuildings.add(new ResidentialBuilding(
				new Address(new Location(53.2902, -6.3444), "D06X2N3", "Trinity Hall", "Trinity College Dublin"), 3));

		// Commercial Buildings (Businesses)
		commercialBuildings.add(new CommercialBuilding("Griffith College",
				new Address(new Location(53.3400, -6.2600), "D08V04N", "S Circular Rd", "Dublin 8"), "8:30 AM - 9 PM",
				"www.griffith.ie"));

		commercialBuildings.add(new CommercialBuilding("Dundrum Town Centre",
				new Address(new Location(53.2857, -6.2416), "D16C9A3", "Sandyford Rd", "Dublin 16"),
				"9:00 AM - 6:00 PM", "www.dundrum.ie"));

		// Buildings without web-site URL or opening hours
		commercialBuildings.add(new CommercialBuilding("Grafton Street",
				new Address(new Location(53.3419, -6.2600), "D02FH21", "Grafton St", "Dublin 2")));

		Scanner scanner = new Scanner(System.in);
		int choice;

		do {
			// Menu which has 4 options for the user to choose
			System.out.println("\nMenu:");
			System.out.println("1. Find a Building by its EirCode.");
			System.out.println("2. Get a Building's EirCode by coordinates.");
			System.out.println("3. Get distance between two buildings.");
			System.out.println("4. Quit");
			System.out.print("Enter your choice: ");
			choice = scanner.nextInt();
			scanner.nextLine(); // Creating newline

			switch (choice) {
			case 1:
				System.out.print("Enter EirCode: ");
				String eirCode = scanner.nextLine();
				findBuildingByEirCode(residentialBuildings, commercialBuildings, eirCode);
				break;

			case 2:
				System.out.print("Enter Latitude: ");
				double lat = scanner.nextDouble();
				System.out.print("Enter Longitude: ");
				double lon = scanner.nextDouble();
				scanner.nextLine();
				findBuildingByCoordinates(residentialBuildings, commercialBuildings, lat, lon);
				break;

			case 3:
				System.out.print("Enter EirCode of the first building: ");
				String eirCode1 = scanner.nextLine();
				System.out.print("Enter EirCode of the second building: ");
				String eirCode2 = scanner.nextLine();
				calculateDistanceBetweenBuildings(residentialBuildings, commercialBuildings, eirCode1, eirCode2);
				break;

			case 4:
				System.out.println("Exiting...");
				break;

			default:
				System.out.println("Invalid choice, try again.");
				break;
			}

		} while (choice != 4);

		scanner.close();
	}

	// Method to find and display building by EirCode
	private static void findBuildingByEirCode(ArrayList<ResidentialBuilding> residentialBuildings,
			ArrayList<CommercialBuilding> commercialBuildings, String eirCode) {
		for (ResidentialBuilding building : residentialBuildings) {
			if (building.getAddress().getEircode().equalsIgnoreCase(eirCode)) {
				System.out.println("Location: " + building.getAddress().getAddress());
				System.out.println("Description: Residential Building");
				System.out.println("Building Number: " + building.getBuildingNumber());
				return;
			}
		}
		for (CommercialBuilding building : commercialBuildings) {
			if (building.getAddress().getEircode().equalsIgnoreCase(eirCode)) {
				System.out.println("Location: " + building.getAddress().getAddress());
				System.out.println("Description: Commercial Building");
				System.out.println("Name: " + building.getName());
				System.out.println("Opening Hours: " + building.getOpeningHours());
				System.out.println("Website: " + building.getWebsiteUrl());
				return;
			}
		}
		System.out.println("Building not found with the given EirCode.");
	}

	// Method to find building by coordinates
	private static void findBuildingByCoordinates(ArrayList<ResidentialBuilding> residentialBuildings,
			ArrayList<CommercialBuilding> commercialBuildings, double lat, double lon) {
		for (ResidentialBuilding building : residentialBuildings) {
			if (Math.abs(building.getAddress().getLocation().getLatitude() - lat) < 0.0001
					&& Math.abs(building.getAddress().getLocation().getLongitude() - lon) < 0.0001) {
				System.out.println("EirCode: " + building.getAddress().getEircode());
				return;
			}
		}
		for (CommercialBuilding building : commercialBuildings) {
			if (Math.abs(building.getAddress().getLocation().getLatitude() - lat) < 0.0001
					&& Math.abs(building.getAddress().getLocation().getLongitude() - lon) < 0.0001) {
				System.out.println("EirCode: " + building.getAddress().getEircode());
				return;
			}
		}
		System.out.println("No building found at the given coordinates.");
	}

	// Method for calculating and displaying the distance between two buildings
	// using the distance method
	private static void calculateDistanceBetweenBuildings(ArrayList<ResidentialBuilding> residentialBuildings,
			ArrayList<CommercialBuilding> commercialBuildings, String eirCode1, String eirCode2) {
		// Find the location of the first building using the first EirCode
		Location loc1 = findLocationByEirCode(residentialBuildings, commercialBuildings, eirCode1);
		// Find the location of the second building using the second EirCode
		Location loc2 = findLocationByEirCode(residentialBuildings, commercialBuildings, eirCode2);
		// If both locations are found, calculate and display the distance between them
		if (loc1 != null && loc2 != null) {
			double dist = distance(loc1, loc2); // Now using Location objects directly
			System.out.println("The distance between the two buildings is: " + dist + " km");
		} else {
			System.out.println("One or both EirCodes are invalid.");
		}
	}

	// Helper method to find the Location by EirCode
	private static Location findLocationByEirCode(ArrayList<ResidentialBuilding> residentialBuildings,
			ArrayList<CommercialBuilding> commercialBuildings, String eirCode) {
		// Search through the residential buildings list
		for (ResidentialBuilding building : residentialBuildings) {
			// Compare EirCode ignoring case sensitivity for flexibility in input
			if (building.getAddress().getEircode().equalsIgnoreCase(eirCode)) {
				return building.getAddress().getLocation(); // Return location if EirCode matches
			}
		}
		// Searches through the commercial buildings list
		for (CommercialBuilding building : commercialBuildings) {
			if (building.getAddress().getEircode().equalsIgnoreCase(eirCode)) {
				return building.getAddress().getLocation();
			}
		}
		// Return null if the EirCode is not found in any of buildings list
		return null;
	}
}
