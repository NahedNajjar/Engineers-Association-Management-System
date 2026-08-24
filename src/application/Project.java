package application;

import java.sql.Date;

public class Project {
	@Override
	public String toString() {
		return "Project [Project ID =" + prjID + "\n"+" Project Name = " + name + "\n"+" Governorate = " + governorate +"\n"+ " Address = " + address+"\n"+
				 " StartDate = " + startDate+"\n" + " EndDate = " + endDate +"\n"+ " project Description = " + projectDescription+"\n"
				+ " implementation Phase = " + implementationPhase +"\n"+ " Engineer ID = " + EngineerID +"\n"
				+ " number OF Implementing Participants = " + numberOFImplementingParticipants + "\n"+" investment Amount = "
				+ investmentAmount + "\n"+"]";
	}
	public Project(int prjID, String name, String governorate, String address, Date startDate, Date endDate,
			String projectDescription, int implementationPhase, int engineerID, int numberOFImplementingParticipants,
			int investmentAmount) {
		super();
		this.prjID = prjID;
		this.name = name;
		this.governorate = governorate;
		this.address = address;
		this.startDate = startDate;
		this.endDate = endDate;
		this.projectDescription = projectDescription;
		this.implementationPhase = implementationPhase;
	this.	EngineerID = engineerID;
		this.numberOFImplementingParticipants = numberOFImplementingParticipants;
		this.investmentAmount = investmentAmount;
	}
	public int getPrjID() {
		return prjID;
	}
	Project(){
		
	}
	public void setPrjID(int prjID) {
		this.prjID = prjID;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getGovernorate() {
		return governorate;
	}
	public void setGovernorate(String governorate) {
		this.governorate = governorate;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public Date getStartDate() {
		return startDate;
	}
	public void setStartDate(Date startDate) {
		this.startDate = startDate;
	}
	public Date getEndDate() {
		return endDate;
	}
	public void setEndDate(Date endDate) {
		this.endDate = endDate;
	}
	public String getProjectDescription() {
		return projectDescription;
	}
	public void setProjectDescription(String projectDescription) {
		this.projectDescription = projectDescription;
	}
	public int getImplementationPhase() {
		return implementationPhase;
	}
	public void setImplementationPhase(int implementationPhase) {
		this.implementationPhase = implementationPhase;
	}
	public int getEngineerID() {
		return EngineerID;
	}
	public void setEngineerID(int engineerID) {
		EngineerID = engineerID;
	}
	public int getNumberOFImplementingParticipants() {
		return numberOFImplementingParticipants;
	}
	public void setNumberOFImplementingParticipants(int numberOFImplementingParticipants) {
		this.numberOFImplementingParticipants = numberOFImplementingParticipants;
	}
	public int getInvestmentAmount() {
		return investmentAmount;
	}
	public void setInvestmentAmount(int investmentAmount) {
		this.investmentAmount = investmentAmount;
	}
	 public Project(int projectId, int totalIncome, int totalExpense, String projectName, String projectGovernorate,
             String projectAddress, Date startDate, Date endDate, String projectDescription,
             int implementationPhase, int projectManager, int numberOfEngineers, int investmentAmount) {
  this.prjID = projectId;
  this.totalIncome = totalIncome;
  this.totalExpense = totalExpense;
  this.name = projectName;
  this.governorate = projectGovernorate;
  this.address = projectAddress;
  this.startDate = startDate;
  this.endDate = endDate;
  this.projectDescription = projectDescription;
  this.implementationPhase = implementationPhase;
  this.projectManager = projectManager;
  this.numberOfEngineers = numberOfEngineers;
  this.investmentAmount = investmentAmount;
}
	  int totalIncome;
	     int totalExpense;
	      int projectManager;
	      int numberOfEngineers;
	int prjID;
	String name; 
	String governorate;
	String address;
	Date startDate;
	Date endDate;
	String projectDescription;
	int implementationPhase; 
	int EngineerID;
	int numberOFImplementingParticipants;
	int investmentAmount;
	
		
		
		
		
		
		
		
	
	
	
	
}
