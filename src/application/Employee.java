package application;

public class Employee {
    @Override
	public String toString() {
		return "Employee [Employee Id = " + id +"\n"+ "Employee Name = " + name + " Manager ID = " + managerId + "\n"+"Gender = " + gender
				+"\n "+"Marital Status = " + maritalStatus + "\n"+"City Or Village = " + cityOrVillage + "\n"+"Street = " + street
				+"\n "+"Email = " + email + "]";
	}

	private int id;
    private String name;
    private int managerId;
    private String gender;
    private String maritalStatus;
    private String cityOrVillage;
    private String street;
    private String email;


    public Employee(int id, String name, int managerId , String gender, String maritalStatus, String cityOrVillage, String street, String email) {
        this.id = id;
        this.name = name;
        this.managerId = managerId;
        this.gender = gender;
        this.maritalStatus = maritalStatus;
        this.cityOrVillage = cityOrVillage;
        this.street = street;
        this.email = email;


        
    }
Employee(){
	
}
    // Getters and setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getManagerId() { return managerId; }
    public void setManagerId(int managerId) { this.managerId = managerId; }

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public String getMaritalStatus() {
		return maritalStatus;
	}

	public void setMaritalStatus(String maritalStatus) {
		this.maritalStatus = maritalStatus;
	}

	public String getCity() {
		return cityOrVillage;
	}

	public void setCity(String city) {
		this.cityOrVillage = city;
	}

	public String getStreet() {
		return street;
	}

	public void setStreet(String street) {
		this.street = street;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}


    
}
