package has_a_relationship;

public class Address {
	private String areaname;
	private int pincode;
	private String cityname;
	
	private LocalAddress localaddress;
	private PermanentAddress permanentAddress;
	
	
	public PermanentAddress getPermanentAddress() {
		return permanentAddress;
	}
	public void setPermanentAddress(PermanentAddress permanentAddress) {
		this.permanentAddress = permanentAddress;
	}
	public LocalAddress getLocaladdress() {
		return localaddress;
	}
	public void setLocaladdress(LocalAddress localaddress) {
		this.localaddress = localaddress;
	}
	
	
	public String getAreaname() {
		return areaname;
	}
	public void setAreaname(String areaname) {
		this.areaname = areaname;
	}
	public int getPincode() {
		return pincode;
	}
	public void setPincode(int pincode) {
		this.pincode = pincode;
	}
	public String getCityname() {
		return cityname;
	}
	public void setCityname(String cityname) {
		this.cityname = cityname;
	}

}
