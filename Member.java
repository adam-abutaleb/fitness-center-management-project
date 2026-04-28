public class Member {
    //declare the data members for use in the program
    private String firstName;
    private String lastName;
    private int birthYear;
    private String gender;
    private String phoneNumber;
    private double weight;
    private int height;
    private double wklyWorkoutHours;
    


    //create constructors for when main creates an object of this class
    public Member(String userFirstName, String userLastName, int userBirthYear, String userGender,
    String userPhoneNumber, double userWeight, int userHeight, double userWklyWorkoutHours) {
        firstName = userFirstName;
        lastName = userLastName;
        birthYear = userBirthYear;
        gender = userGender;
        phoneNumber = userPhoneNumber;
        weight = userWeight;
        height = userHeight;
        wklyWorkoutHours = userWklyWorkoutHours;
    }

    //overload the constructor
    public Member() {
        firstName = "Joe";
        lastName = "Random";
        birthYear = 2000;
        gender = "Unknown";
        phoneNumber = "NO_PHONE_NUMBER";
        weight = 1;
        height = 2;
        wklyWorkoutHours = 0;
    }    
    //add mutators and accesors for all of the private data members
    //first name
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
    //phoneNumber
    public void setPhoneNumber(String userPhoneNumber) {
        this.phoneNumber = userPhoneNumber;
    } public String getPhoneNumber() { return phoneNumber; }
    //weight
    public void setWeight(double userWeight) {
        this.weight = userWeight;
    } public double getWeight() { return weight; }
    //height
    public void setHeight(int userHeight) {
        this.height = userHeight;
    } public int getHeight() { return height; } 
    //wklyWorkoutHours
    public void setWklyWorkoutHours(double userWklyWorkoutHours) {
        this.wklyWorkoutHours = userWklyWorkoutHours;
    } public double getWklyWorkoutHours() { return wklyWorkoutHours; }
   

    //method that is designed to output member information
    public void outputMemberInformation(int memberNumber) {
        int age = 2026 - birthYear;
        double bmi = ((weight/Math.pow(height, 2)) * 703);
        double yearlyWorkoutHours = wklyWorkoutHours * 52;

        //start outputting the information
        //print the name
        System.out.println("Member #" + memberNumber + ": " + firstName + " " + lastName);
        //print age in 2026
        System.out.println("Age in 2026: " + age);
        //print BMI
        System.out.printf("BMI: %.2f\n", bmi);
        //print yearly workout hours
        System.out.printf("Yearly Workout Hours: %.2f\n", yearlyWorkoutHours);
   
        System.out.println("");
    }

    //method to find BMI classification
    public String getBMIClassification() {
        double bmi = ((weight/Math.pow(height, 2)) * 703);

        if (bmi < 18.5) {
            return  "Underweight";
        } else if (bmi < 25) {
            return "Healthy";
        } else if (bmi < 30) {
            return  "Overweight";
        } else {
            return "Obese";
        }
            
    }
    //method to find activity level classification
    public String getActivityLevelClassification() {
        if (wklyWorkoutHours < 1.0) {
                return "Sedentary";
            } else if (wklyWorkoutHours < 4.0) {
                return "Moderately Active";
            } else {
                return "Highly Active";
            }
        
    }

}

