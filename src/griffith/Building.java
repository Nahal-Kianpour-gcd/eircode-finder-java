/* Student name:Nahal Kianpour Lirharani
 * Student number:3124767
 *Date of submission: 19/10/2024
 */

package griffith;

public class Building {
	// Attributes for the building
	private String name;
	private Address address; // Can be null if not provided

	// Constructor which accepts a name and address
	public Building(String name, Address address) {
		this.name = name;
		this.address = address;
	}

	// Constructor which only accepts a name
	public Building(String name) {
		this.name = name;
		this.address = null; // The address is not given
	}

	// Getter for name
	public String getName() {
		return name;
	}

	// Setter for name
	public void setName(String name) {
		this.name = name;
	}

	// Getter for address
	public Address getAddress() {
		return address;
	}

	// Setter for address
	public void setAddress(Address address) {
		this.address = address;
	}
}
