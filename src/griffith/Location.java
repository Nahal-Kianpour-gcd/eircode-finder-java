/* Student name:Nahal Kianpour Lirharani
 * Student number:3124767
 *Date of submission: 19/10/2024
 */

package griffith;

public class Location {
	// Attributes for the coordinates
	private double latitude;
	private double longitude;

	// Constructor to initialize the coordinates
	public Location(double latitude, double longitude) {
		this.latitude = latitude;
		this.longitude = longitude;
	}

	// Getter for latitude
	public double getLatitude() {
		return latitude;
	}

	// Setter for latitude
	public void setLatitude(double latitude) {
		this.latitude = latitude;
	}

	// Getter for longitude
	public double getLongitude() {
		return longitude;
	}

	// Setter for longitude
	public void setLongitude(double longitude) {
		this.longitude = longitude;
	}

}
