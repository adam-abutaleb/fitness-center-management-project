public class Trainer {
    //declare the data members for use in the program
    private String firstName;
    private String lastName;
    private int birthYear;
    private String gender;
    private String specialty;
    private double wklyTrainingHours;
    private double hourlyPayRate;
    private String certification;
    private double weeklySalary;
    private double annualSalary;



    //create constructors for when main creates an object of this class
    public Trainer(String userFirstName, String userLastName, int userBirthYear, String userGender,
    String userSpecialty, double userWklyTrainingHours, double userHourlyPayRate, String userCertification, 
    double userWeeklySalary, double userAnnualSalary) {
        firstName = userFirstName;
        lastName = userLastName;
        birthYear = userBirthYear;
        gender = userGender;
        specialty = userSpecialty;
        wklyTrainingHours = userWklyTrainingHours;
        hourlyPayRate = userHourlyPayRate;
        certification = userCertification;
        weeklySalary = userWeeklySalary;
        annualSalary = userAnnualSalary;
    } 

    //overload the constructor
    public Trainer() {
        firstName = "Joe";
        lastName = "Random";
        birthYear = 2000;
        gender = "UNKNOWN";
        specialty = "NO SPECIALTY";
        wklyTrainingHours = -1;
        hourlyPayRate = 2;
        certification = "NOT SURE";
        weeklySalary = 2;
        annualSalary = 2;
    }

    //add mutators and accesors for all of my private data members
    //firstName
    public void setFirstName(String userFirstName) {
        this.firstName = userFirstName;
    } public String getFirstName() { return firstName; }
    //last name
    public void setLastName(String userLastName) {
        this.lastName = userLastName;
    } public String getLastName() { return lastName; }
    //birth year
    public void setBirthYear(int userBirthYear) {
        this.birthYear = userBirthYear;
    } public int getBirthYear() { return birthYear; }
    //gender
    public void setGender(String userGender) {
        this.gender = userGender;
    } public String getGender() { return gender; }
    //specialty
    public void setSpecialty(String userSpecialty) {
        this.specialty = userSpecialty;
    } public String getSpecialty() { return specialty; }
    //wklyTrainingHours
    public void setWklyTrainingHours(double userWklyTrainingHours) {
        this.wklyTrainingHours = userWklyTrainingHours;
    } public double getWklyTrainingHours () { return wklyTrainingHours; }
    //hourly pay rate
    public void setHourlyPayRate (double userHourlyPayRate) {
        this.hourlyPayRate = userHourlyPayRate;
    } public double getHourlyPayRate () { return hourlyPayRate; }
    //certification
    public void setCertification (String userCertification) {
        this.certification = userCertification;
    } public String getCertification () { return certification; }
    //weeklySalary
    public void setWeeklySalary (double userWeeklySalary) {
        this.weeklySalary = userWeeklySalary;
    } public double getWeeklySalary () { return weeklySalary; }
    //annual Salary
    public void setAnnualSalary (double userAnnualSalary) {
        this.annualSalary = userAnnualSalary; 
    } public double getAnnualSalary () { return annualSalary; }

}
