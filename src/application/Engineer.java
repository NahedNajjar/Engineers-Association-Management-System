package application;

import java.math.BigInteger;
import java.util.Calendar;
import java.util.GregorianCalendar;

import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;

public class Engineer {

//	Alert alert = new Alert(AlertType.ERROR);
	Calendar calendar = new GregorianCalendar();

	private int EngineerID;
	private String fullName;
	private String gender;
	private String maritalStatus;
	private String placeOfBirth;
	private String dateOfBirth;
	private int IDNumber;
	private String buildingNumber;
	private String neighborhood;
	private String street;
	private String cityOrVillage;
	private String mailbox;
	private String email;
	private String branch;
	private float avarage;
	private int GraduationYear;
	private String countryOrAgencyIssued;
	private String universityName;
	private String dateOfGraduation;
	private String universityLocation;
	private String portfolio;
	private String generalSpecialization;
	private String specificSpecialization;
	private int universityID;
	private int startYear;
	private int endYear;
	private int totalCreditsHours;
	private int totalEngineeringHours;
	private String nameOfGraduationProject;
	private int OrgID;
	private int memberShipID;
	private String jobSituation;

	public Engineer(int EngineerID, int IDNumber, String fullName, String gender, String maritalStatus,
			String cityOrVillage, float average, int graduationYear, String universityName, int orgID,
			String jobSituation) {
		super();
		setEngineerID(EngineerID);
		setFullName(fullName);
		setGender(gender);
		setMaritalStatus(maritalStatus);
		setCityOrVillage(cityOrVillage);
		setAvarage(average);
		setGraduationYear(graduationYear);
		setUniversityName(universityName);
		setOrgID(orgID);
		setJobSituation(jobSituation);
	}

	public Engineer(int EngineerID, String fullName, String gender, String maritalStatus, String placeOfBirth,
			String dateOfBirth, int  iDNumber, String buildingNumber, String neighborhood, String street,
			String cityOrVillage, String mailbox, String email, String branch, float average, int graduationYear,
			String countryOrAgencyIssued, String universityName, String dateOfGraduation, String universityLocation,
			String portfolio, String generalSpecialization, String specificSpecialization, int universityID,
			int startYear, int endYear, int totalCreditsHours, int totalEngineeringHours,
			String nameOfGraduationProject, int orgID, int memberShipID, String jobSituation) {
		super();
		setEngineerID(EngineerID);
		setFullName(fullName);
		setGender(gender);
		setMaritalStatus(maritalStatus);
		setPlaceOfBirth(placeOfBirth);
		setDateOfBirth(dateOfBirth);
		setIDNumber(iDNumber);
		setBuildingNumber(buildingNumber);
		setNeighborhood(neighborhood);
		setStreet(street);
		setCityOrVillage(cityOrVillage);
		setMailbox(mailbox);
		setEmail(email);
		setBranch(branch);
		setAvarage(average);
		setGraduationYear(graduationYear);
		setCountryOrAgencyIssued(countryOrAgencyIssued);
		setUniversityName(universityName);
		setDateOfGraduation(dateOfGraduation);
		setUniversityLocation(universityLocation);
		setPortfolio(portfolio);
		setGeneralSpecialization(generalSpecialization);
		setSpecificSpecialization(specificSpecialization);
		setUniversityID(universityID);
		setStartYear(startYear);
		setEndYear(endYear);
		setTotalCreditsHours(totalCreditsHours);
		setTotalEngineeringHours(totalEngineeringHours);
		setNameOfGraduationProject(nameOfGraduationProject);
		setOrgID(orgID);
		setMemberShipID(memberShipID);
		setJobSituation(jobSituation);
	}

//	public void errorAlertMethod_date() {
//		alert.setTitle("Error about date");
//		alert.setContentText("Make sure the date is valid,in form mm/dd/yy.");
//		alert.show();
//	}

	public int getEngineerID() {
		return EngineerID;
	}

	public void setEngineerID(int EngineerID) {
		this.EngineerID = EngineerID;
	}

	public String getFullName() {
		return fullName;
	}

	public void setFullName(String fullName) {
		this.fullName = fullName;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		if (gender.compareTo("M".toUpperCase()) == 0 || gender.compareTo("F".toUpperCase()) == 0)
			this.gender = gender;
//		else {
//			alert.setTitle("The engineer's gender not correct ");
//			alert.setContentText(" Gender must be F/M");
//			alert.show();
//		}
	}

	public String getMaritalStatus() {
		return maritalStatus;
	}

	public void setMaritalStatus(String maritalStatus) {
		this.maritalStatus = maritalStatus;
	}

	public String getPlaceOfBirth() {
		return placeOfBirth;
	}

	public void setPlaceOfBirth(String placeOfBirth) {
		this.placeOfBirth = placeOfBirth;
	}

	public String getDateOfBirth() {
		return dateOfBirth;
	}

	public void setDateOfBirth(String dateOfBirth) {
		String[] date = dateOfBirth.split("/");
		if (date.length == 3) {
			int d0 = Integer.parseInt(date[0].trim());
			int d1 = Integer.parseInt(date[1].trim());
			int d2 = Integer.parseInt(date[2].trim());
			if ((d0 <= 12 && d0 > 0) && (d1 <= 31 && d1 > 0) && (d2 <= calendar.get(Calendar.YEAR) && d2 >= 1948)) {
				this.dateOfBirth = dateOfBirth;
			}			}
//		} else {
//			errorAlertMethod_date();
//		}
	}

	public int getIDNumber() {
		return IDNumber;
	}

	public void setIDNumber(int iDNumber) {
		IDNumber = iDNumber;
	}

	public String getBuildingNumber() {
		return buildingNumber;
	}

	public void setBuildingNumber(String buildingNumber) {
		this.buildingNumber = buildingNumber;
	}

	public String getNeighborhood() {
		return neighborhood;
	}

	public void setNeighborhood(String neighborhood) {
		this.neighborhood = neighborhood;
	}

	public String getStreet() {
		return street;
	}

	public void setStreet(String street) {
		this.street = street;
	}

	public String getCityOrVillage() {
		return cityOrVillage;
	}

	public void setCityOrVillage(String cityOrVillage) {
		this.cityOrVillage = cityOrVillage;
	}

	public String getMailbox() {
		return mailbox;
	}

	public void setMailbox(String mailbox) {
		this.mailbox = mailbox;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getBranch() {
		return branch;
	}

	public void setBranch(String branch) {
		this.branch = branch;
	}

	public float getAvarage() {
		return avarage;
	}

	public void setAvarage(float avarage) {
		this.avarage = avarage;
	}

	public int getGraduationYear() {
		return GraduationYear;
	}

	public void setGraduationYear(int graduationYear) {
		GraduationYear = graduationYear;
	}

	public String getCountryOrAgencyIssued() {
		return countryOrAgencyIssued;
	}

	public void setCountryOrAgencyIssued(String countryOrAgencyIssued) {
		this.countryOrAgencyIssued = countryOrAgencyIssued;
	}

	public String getUniversityName() {
		return universityName;
	}

	public void setUniversityName(String universityName) {
		this.universityName = universityName;
	}

	public String getDateOfGraduation() {
		return dateOfGraduation;
	}

	public void setDateOfGraduation(String dateOfGraduation) {
		String[] date = dateOfGraduation.split("/");
		if (date.length == 3) {
			int d0 = Integer.parseInt(date[0].trim());
			int d1 = Integer.parseInt(date[1].trim());
			int d2 = Integer.parseInt(date[2].trim());
			if ((d0 <= 12 && d0 > 0) && (d1 <= 31 && d1 > 0) && (d2 <= calendar.get(Calendar.YEAR) && d2 >= 1948)) {
				this.dateOfGraduation = dateOfGraduation;
			}
		} 
//		else {
//			errorAlertMethod_date();1
//		}
	}

	public String getUniversityLocation() {
		return universityLocation;
	}

	public void setUniversityLocation(String universityLocation) {
		this.universityLocation = universityLocation;
	}

	public String getPortfolio() {
		return portfolio;
	}

	public void setPortfolio(String portfolio) {
		this.portfolio = portfolio;
	}

	public String getGeneralSpecialization() {
		return generalSpecialization;
	}

	public void setGeneralSpecialization(String generalSpecialization) {
		this.generalSpecialization = generalSpecialization;
	}

	public String getSpecificSpecialization() {
		return specificSpecialization;
	}

	public void setSpecificSpecialization(String specificSpecialization) {
		this.specificSpecialization = specificSpecialization;
	}

	public int getUniversityID() {
		return universityID;
	}

	public void setUniversityID(int universityID) {
		this.universityID = universityID;
	}

	public int getStartYear() {
		return startYear;
	}

	public void setStartYear(int startYear) {
		this.startYear = startYear;
	}

	public int getEndYear() {
		return endYear;
	}

	public void setEndYear(int endYear) {
		this.endYear = endYear;
	}

	public int getTotalCreditsHours() {
		return totalCreditsHours;
	}

	public void setTotalCreditsHours(int totalCreditsHours) {
		this.totalCreditsHours = totalCreditsHours;
	}

	public int getTotalEngineeringHours() {
		return totalEngineeringHours;
	}

	public void setTotalEngineeringHours(int totalEngineeringHours) {
		this.totalEngineeringHours = totalEngineeringHours;
	}

	public String getNameOfGraduationProject() {
		return nameOfGraduationProject;
	}

	public void setNameOfGraduationProject(String nameOfGraduationProject) {
		this.nameOfGraduationProject = nameOfGraduationProject;
	}

	public int getOrgID() {
		return OrgID;
	}

	public void setOrgID(int orgID) {
		OrgID = orgID;
	}

	public int getMemberShipID() {
		return memberShipID;
	}

	public void setMemberShipID(int memberShipID) {
		this.memberShipID = memberShipID;
	}

	public String getJobSituation() {
		return jobSituation;
	}

	public void setJobSituation(String jobSituation) {
		this.jobSituation = jobSituation;
	}

}
