/* Student name:Nahal Kianpour Lirharani
 * Student number:3124767
 *Date of submission: 19/10/2024
 */

package griffith;

public class CommercialBuilding extends Building {
	private String openingHours;
	private String websiteUrl;

	// Constructor including name, address, opening hours, and web-site URL
	public CommercialBuilding(String name, Address address, String openingHours, String websiteUrl) {
		super(name, address); // Call the superclass constructor with name and address
		this.openingHours = openingHours;
		this.websiteUrl = websiteUrl;
	}

	// Second constructor: allows creating a CommercialBuilding without opening
	// hours and web-site URL
	public CommercialBuilding(String name, Address address) {
		super(name, address); // Call the superclass constructor with name and address
		this.openingHours = "Not available"; // Default value
		this.websiteUrl = "Not available"; // Default value
	}

	// Getter for opening hours
	public String getOpeningHours() {
		return openingHours;
	}

	// Setter for opening hours
	public void setOpeningHours(String openingHours) {
		this.openingHours = openingHours;
	}

	// Getter for website URL
	public String getWebsiteUrl() {
		return websiteUrl;
	}

	// Setter for website URL
	public void setWebsiteUrl(String websiteUrl) {
		this.websiteUrl = websiteUrl;
	}

	// Method to get information about the building
	public String getInfo() {
		String info = "Name: " + getName() + "\nAddress: " + getAddress().getAddress() + "\nOpening Hours: "
				+ (openingHours != null ? openingHours : "Not available") + "\nWebsite URL: "
				+ (websiteUrl != null ? websiteUrl : "Not available");
		return info;
	}
}
