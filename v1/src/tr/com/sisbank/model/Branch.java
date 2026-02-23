package tr.com.sisbank.model;

public class Branch extends BaseModel{
	
	
	private String branchName;
	private String branchCity;
	private String branchCounty;
	private int zipcode;
	private String address;
	
	
	public String getBranchName() {
		return branchName;
	}
	public void setBranchName(String branchName) {
		this.branchName = branchName;
	}
	public String getBranchCity() {
		return branchCity;
	}
	public void setBranchCity(String branchCity) {
		this.branchCity = branchCity;
	}
	public String getBranchCounty() {
		return branchCounty;
	}
	public void setBranchCounty(String branchCounty) {
		this.branchCounty = branchCounty;
	}
	public int getZipcode() {
		return zipcode;
	}
	public void setZipcode(int zipcode) {
		this.zipcode = zipcode;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	


}
