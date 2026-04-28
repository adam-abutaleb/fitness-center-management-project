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



    //create constructors for when main creates an object of this class
    public Trainer(String userFirstName, String userLastName, int userBirthYear, String userGender,
    String userSpecialty, double userWklyTrainingHours, double userHourlyPayRate, String userCertification) {
        firstName = userFirstName;
        lastName = userLastName;
        birthYear = userBirthYear;
        gender = userGender;
        specialty = userSpecialty;
        wklyTrainingHours = userWklyTrainingHours;
        hourlyPayRate = userHourlyPayRate;
        certification = userCertification;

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
   


    //method that is designed to output trainer information
    public void outputTrainerInformation(int trainerNumber, double avgRating) {
        int age = 2026 - birthYear;
        double weeklySalary = wklyTrainingHours * hourlyPayRate;
        double annualSalary = weeklySalary * 52;
        double tax = annualSalary * 0.05;
        double netIncome = annualSalary - tax;

        //start outputing the information
        System.out.print("Trainer #" + trainerNumber + ": " + firstName + " " + lastName + " | ");
        //print specialty and certification
        System.out.println("Specialty: " + specialty + " | " + "Certified: " + certification);
        //print age in 2026
        System.out.println("Age in 2026: " + age);
        //print weekly pay
        System.out.printf("Weekly pay: $%.2f\n", weeklySalary);
        //print annual salary
        System.out.printf("Annual salary: $%.2f\n", annualSalary);
        //print tax deducted
        System.out.printf("Tax (5%%): $%.2f\n", tax);
        //print net income
        System.out.printf("Net Income: $%.2f\n", netIncome);
        //print average rating
        System.out.printf("Average rating: %.2f\n", avgRating);
        System.out.println("");
    }

    //method that calculates overtime pay
    public double calculateOvertimePay() {
        if (wklyTrainingHours <= 40) {
            return wklyTrainingHours * hourlyPayRate;
        } else {
            return (40 * hourlyPayRate) + ((wklyTrainingHours-40) * 1.5 * hourlyPayRate);
        }
    }

    //method that calculates annual salary
    public double getAnnualSalary() {
        return hourlyPayRate * wklyTrainingHours * 52;
    }

    //method to find trainer quality of servie
    public String getTrainerServiceQuality(double avgRating) {
        if (avgRating < 3.0) {
                return "Poor Service";
            } else if (avgRating < 5.0) {
                return "Good Service";
            } else {
                return "Excellent Service";
            }

    }
   
    

}
