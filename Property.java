package Model;

public class Property {

	private int id;
    private int landlordId;
    private String address;
    private String type;
    private double rent;
    private String status;

    public Property() {}

    public Property(int id, int landlordId, String address,
                    String type, double rent, String status) {
        this.id = id;
        this.landlordId = landlordId;
        this.address = address;
        this.type = type;
        this.rent = rent;
        this.status = status;
    }

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public int getLandlordId() {
		return landlordId;
	}

	public void setLandlordId(int landlordId) {
		this.landlordId = landlordId;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public double getRent() {
		return rent;
	}

	public void setRent(double rent) {
		this.rent = rent;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

}
