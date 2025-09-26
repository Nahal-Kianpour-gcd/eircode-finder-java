/* Student name:Nahal Kianpour Lirharani
 * Student number:3124767
 *Date of submission: 19/10/2024
 */

package griffith;

public class ResidentialBuilding extends Building {
	private int buildingNumber;

	// Constructor which accepts name, address, and building number
	public ResidentialBuilding(String name, Address address, int buildingNumber) {
		super(name, address); // Calls the constructor of the superclass Building

		this.buildingNumber = buildingNumber;
	}

	// Constructor without a name, setting name to an empty string
	public ResidentialBuilding(Address address, int buildingNumber) {

		super("", address); // Calls the superclass constructor with an empty string for the name

		this.buildingNumber = buildingNumber;
	}

	// Getter for building number
	public int getBuildingNumber() {
		return buildingNumber;
	}

	// Setter for building number
	public void setBuildingNumber(int buildingNumber) {
		this.buildingNumber = buildingNumber;
	}
}
