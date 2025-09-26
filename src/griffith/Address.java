/* Student name:Nahal Kianpour Lirharani
 * Student number:3124767
 *Date of submission: 19/10/2024
 */

package griffith;

public class Address {
	// Attributes for the address
	private Location location;
	private String eircode;
	private String streetName;
	private String cityTown;

	// Constructor

	public Address(Location location, String eircode, String streetName, String cityTown) {

		this.location = location;
		this.eircode = eircode;
		this.streetName = streetName;
		this.cityTown = cityTown;
	}

	// Getter for location
	public Location getLocation() {
		return location;
	}

	// Setter for location
	public void setLocation(Location location) {
		this.location = location;
	}

	// Getter for eircode
	public String getEircode() {
		return eircode;
	}

	// Setter for eircode
	public void setEircode(String eircode) {
		this.eircode = eircode;
	}

	// Getter for street name
	public String getStreetName() {
		return streetName;
	}

	// Setter for street name
	public void setStreetName(String streetName) {
		this.streetName = streetName;
	}

	// Getter for city/town
	public String getCityTown() {
		return cityTown;
	}

	// Setter for city/town
	public void setCityTown(String cityTown) {
		this.cityTown = cityTown;
	}

	// Method to get the full address as one string
	public String getAddress() {
		return eircode + ", " + streetName + ", " + cityTown;
	}
}
