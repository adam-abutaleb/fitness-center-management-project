import java.util.Scanner;

public class fitnessCenterManagementProject {
    public static void main(String[] args) {
        Scanner scnr = new Scanner(System.in);

        
        //This first section will be to gather all the information for the three trainers
        
        
        //trainer #1
        System.out.println("Enter information for trainer one: ");
        //first name
        System.out.print("First name: ");
        String tr1FirstName = scnr.next();
        //last name
        System.out.print("Last name: ");
        String tr1LastName = scnr.next();
        //year of birth
        System.out.print("Year of birth: ");
        int tr1BirthYear = scnr.nextInt();
        //gender
        System.out.print("Gender (Male/Female): ");
        String tr1Gender = scnr.next();
        //specialty
        System.out.print("Specialty (Strength, Cardio, Yoga, or Rehab): ");
        String tr1Specialty = scnr.next();
        //weekly training hours
        System.out.print("Weekly training hours: ");
        double tr1WklyTrainingHours = scnr.nextDouble();
        //hourly pay rate
        System.out.print("Hourly pay rate: ");
        double tr1HourlyPayRate = scnr.nextDouble();
        //certfication
        System.out.print("Is trainer one certified? (Yes/No): ");
        String tr1Certification = scnr.next();

        //find age in 2026
        int tr1Agein2026 = 2026 - tr1BirthYear;
        //find weekly pay 
        double tr1WklyPayRate = tr1WklyTrainingHours * tr1HourlyPayRate;
        //find anual salary
        double tr1AnnualSalary = tr1WklyPayRate * 52;
        //find tax
        double tr1TaxDeduct = tr1AnnualSalary * 0.05;
        //find net income
        double tr1NetIncome = tr1AnnualSalary - tr1TaxDeduct;


        //trainer #2
        System.out.println("");
        System.out.println("Enter information for trainer two: ");
        //first name
        System.out.print("First name: ");
        String tr2FirstName = scnr.next();
        //last name
        System.out.print("Last name: ");
        String tr2LastName = scnr.next();
        //year of birth
        System.out.print("Year of birth: ");
        int tr2BirthYear = scnr.nextInt();
        //gender
        System.out.print("Gender (Male/Female): ");
        String tr2Gender = scnr.next();
        //specialty
        System.out.print("Specialty (Strength, Cardio, Yoga, or Rehab): ");
        String tr2Specialty = scnr.next();
        //weekly training hours
        System.out.print("Weekly training hours: ");
        double tr2WklyTrainingHours = scnr.nextDouble();
        //hourly pay rate
        System.out.print("Hourly pay rate: ");
        double tr2HourlyPayRate = scnr.nextDouble();
        //certfication
        System.out.print("Is trainer two certified? (Yes/No): ");
        String tr2Certification = scnr.next();

        //find age in 2026
        int tr2Agein2026 = 2026 - tr2BirthYear;
        //find weekly pay 
        double tr2WklyPayRate = tr2WklyTrainingHours * tr2HourlyPayRate;
        //find anual salary
        double tr2AnnualSalary = tr2WklyPayRate * 52;
        //find tax
        double tr2TaxDeduct = tr2AnnualSalary * 0.05;
        //find net income
        double tr2NetIncome = tr2AnnualSalary - tr2TaxDeduct;

                
        //trainer #3
        System.out.println("");
        System.out.println("Enter information for trainer three: ");
        //first name
        System.out.print("First name: ");
        String tr3FirstName = scnr.next();
        //last name
        System.out.print("Last name: ");
        String tr3LastName = scnr.next();
        //year of birth
        System.out.print("Year of birth: ");
        int tr3BirthYear = scnr.nextInt();
        //gender
        System.out.print("Gender (Male/Female): ");
        String tr3Gender = scnr.next();
        //specialty
        System.out.print("Specialty (Strength, Cardio, Yoga, or Rehab): ");
        String tr3Specialty = scnr.next();
        //weekly training hours
        System.out.print("Weekly training hours: ");
        double tr3WklyTrainingHours = scnr.nextDouble();
        //hourly pay rate
        System.out.print("Hourly pay rate: ");
        double tr3HourlyPayRate = scnr.nextDouble();
        //certfication
        System.out.print("Is trainer three certified? (Yes/No): ");
        String tr3Certification = scnr.next();

        //find age in 2026
        int tr3Agein2026 = 2026 - tr3BirthYear;
        //find weekly pay 
        double tr3WklyPayRate = tr3WklyTrainingHours * tr3HourlyPayRate;
        //find anual salary
        double tr3AnnualSalary = tr3WklyPayRate * 52;
        //find tax
        double tr3TaxDeduct = tr3AnnualSalary * 0.05;
        //find net income
        double tr3NetIncome = tr3AnnualSalary - tr3TaxDeduct;


        
        //This second section will be to gather all the information for the three gym members

        //member #1
        System.out.println("");
        System.out.println("Enter information for member 1");
        //first name
        System.out.print("First name: ");
        String mem1FirstName = scnr.next();
        //last name
        System.out.print("Last name: ");
        String mem1LastName = scnr.next();
        //year of birth
        System.out.print("Year of birth: ");
        int mem1BirthYear = scnr.nextInt();
        //gender
        System.out.print("Gender (Male/Female): ");
        String mem1Gender = scnr.next();
        //phone number
        System.out.print("Phone number: ");
        String mem1PhoneNumber = scnr.next();
        //weight (lb)
        System.out.print("Weight (lb): ");
        double mem1Weight = scnr.nextDouble();
        //height (inches)
        System.out.print("Height (inches): ");
        int mem1Height = scnr.nextInt();
        //wkly workout hours
        System.out.print("Weekly workout hours: ");
        double mem1WklyWorkoutHours = scnr.nextDouble();
        
        //find age in 2026
        int mem1Agein2026 = 2026 - mem1BirthYear;
        //find BMI
        double mem1BMI = (mem1Weight/Math.pow(mem1Height,2)) * 703;
        //find yearly workout hours
        double mem1AnnualWorkoutHours = mem1WklyWorkoutHours * 52;  


        //member #2
        System.out.println("");
        System.out.println("Enter information for member 2");
        //first name
        System.out.print("First name: ");
        String mem2FirstName = scnr.next();
        //last name
        System.out.print("Last name: ");
        String mem2LastName = scnr.next();
        //year of birth
        System.out.print("Year of birth: ");
        int mem2BirthYear = scnr.nextInt();
        //gender
        System.out.print("Gender (Male/Female): ");
        String mem2Gender = scnr.next();
        //phone number
        System.out.print("Phone number: ");
        String mem2PhoneNumber = scnr.next();
        //weight (lb)
        System.out.print("Weight (lb): ");
        double mem2Weight = scnr.nextDouble();
        //height (inches)
        System.out.print("Height (inches): ");
        int mem2Height = scnr.nextInt();
        //wkly workout hours
        System.out.print("Weekly workout hours: ");
        double mem2WklyWorkoutHours = scnr.nextDouble();
        
        //find age in 2026
        int mem2Agein2026 = 2026 - mem2BirthYear;
        //find BMI
        double mem2BMI = (mem2Weight/Math.pow(mem2Height,2)) * 703;
        //find yearly workout hours
        double mem2AnnualWorkoutHours = mem2WklyWorkoutHours * 52; 


        //member #3
        System.out.println("");
        System.out.println("Enter information for member 3");
        //first name
        System.out.print("First name: ");
        String mem3FirstName = scnr.next();
        //last name
        System.out.print("Last name: ");
        String mem3LastName = scnr.next();
        //year of birth
        System.out.print("Year of birth: ");
        int mem3BirthYear = scnr.nextInt();
        //gender
        System.out.print("Gender (Male/Female): ");
        String mem3Gender = scnr.next();
        //phone number
        System.out.print("Phone number: ");
        String mem3PhoneNumber = scnr.next();
        //weight (lb)
        System.out.print("Weight (lb): ");
        double mem3Weight = scnr.nextDouble();
        //height (inches)
        System.out.print("Height (inches): ");
        int mem3Height = scnr.nextInt();
        //wkly workout hours
        System.out.print("Weekly workout hours: ");
        double mem3WklyWorkoutHours = scnr.nextDouble();
        
        //find age in 2026
        int mem3Agein2026 = 2026 - mem3BirthYear;
        //find BMI
        double mem3BMI = (mem3Weight/Math.pow(mem3Height,2)) * 703;
        //find yearly workout hours
        double mem3AnnualWorkoutHours = mem3WklyWorkoutHours * 52; 



        //This section will be responsible for gathering rating inputs
        
        //member 1 ratings
        System.out.println("");
        System.out.println("Enter ratings by member 1 (1-5):");
        System.out.print("Rating for trainer 1: ");
        double mem1RatingOftr1 = scnr.nextDouble();
        System.out.print("Rating for trainer 2: ");
        double mem1RatingOftr2 = scnr.nextDouble();
        System.out.print("Rating for trainer 3: ");
        double mem1RatingOftr3 = scnr.nextDouble(); 

        //member 2 ratings
        System.out.println("");
        System.out.println("Enter ratings by member 2 (1-5):");
        System.out.print("Rating for trainer 1: ");
        double mem2RatingOftr1 = scnr.nextDouble();
        System.out.print("Rating for trainer 2: ");
        double mem2RatingOftr2 = scnr.nextDouble();
        System.out.print("Rating for trainer 3: ");
        double mem2RatingOftr3 = scnr.nextDouble();
        
        //member 3 ratings
        System.out.println("");
        System.out.println("Enter ratings by member 3 (1-5):");
        System.out.print("Rating for trainer 1: ");
        double mem3RatingOftr1 = scnr.nextDouble();
        System.out.print("Rating for trainer 2: ");
        double mem3RatingOftr2 = scnr.nextDouble();
        System.out.print("Rating for trainer 3: ");
        double mem3RatingOftr3 = scnr.nextDouble();
        
        //Calculate the averages
        //trainer 1 
        double tr1AvgRating = ((mem3RatingOftr1 + mem2RatingOftr1 + mem1RatingOftr1) / 3);
        //trainer 2 
        double tr2AvgRating = ((mem3RatingOftr2 + mem2RatingOftr2 + mem1RatingOftr2) / 3);
        //trainer 3 
        double tr3AvgRating = ((mem3RatingOftr3 + mem2RatingOftr3 + mem1RatingOftr3) / 3);


        //this section is to calculate overall statistics
        double gymAnnualSalary = tr1AnnualSalary + tr2AnnualSalary + tr3AnnualSalary;
        double gymPredictedSalary50tr = ((gymAnnualSalary / 3) * 50);
        double gymAvgMemberWeight = ((mem1Weight + mem2Weight + mem3Weight) / 3);
        double gymAvgMemberHeight = ((mem1Height + mem2Height + mem3Height) / 3.0);






        /*PRINTSECTION */
            //   :)SMILE
        //This section will be to output all information collected

        //output the trainers information
        System.out.println("");
        System.out.println("TRAINERS INFORMATION");
        System.out.println("----------------------------------------------------");
        
        //trainer #1
        //print the name
        System.out.print("Trainer #1: " + tr1FirstName + " " + tr1LastName + " | ");
        //print specialty and certification
        System.out.println("Specialty: " + tr1Specialty + " | " + "Certified: " + tr1Certification);
        //print age in 2026
        System.out.println("Age in 2026: " + tr1Agein2026);
        //print weekly pay
        System.out.printf("Weekly pay: $%.2f\n", tr1WklyPayRate);
        //print annual salary
        System.out.printf("Annual salary: $%.2f\n", tr1AnnualSalary);
        //print tax deducted
        System.out.printf("Tax (5%%): $%.2f\n", tr1TaxDeduct);
        //print net income 
        System.out.printf("Net Income: $%.2f\n", tr1NetIncome);
        //print average rating
        System.out.printf("Average rating: %.2f\n", tr1AvgRating);
        System.out.println("");


        //trainer #2
        //print the name
        System.out.print("Trainer #2: " + tr2FirstName + " " + tr2LastName + " | ");
        //print specialty and certification
        System.out.println("Specialty: " + tr2Specialty + " | " + "Certified: " + tr2Certification);
        //print age in 2026
        System.out.println("Age in 2026: " + tr2Agein2026);
        //print weekly pay
        System.out.printf("Weekly pay: $%.2f\n", tr2WklyPayRate);
        //print annual salary
        System.out.printf("Annual salary: $%.2f\n", tr2AnnualSalary);
        //print tax deducted
        System.out.printf("Tax (5%%): $%.2f\n", tr2TaxDeduct);
        //print net income 
        System.out.printf("Net Income: $%.2f\n", tr2NetIncome);
        //print average rating
        System.out.printf("Average rating: %.2f\n", tr2AvgRating);
        System.out.println("");

        
        //trainer #3
        //print the name
        System.out.print("Trainer #3: " + tr3FirstName + " " + tr3LastName + " | ");
        //print specialty and certification
        System.out.println("Specialty: " + tr3Specialty + " | " + "Certified: " + tr3Certification);
        //print age in 2026
        System.out.println("Age in 2026: " + tr3Agein2026);
        //print weekly pay
        System.out.printf("Weekly pay: $%.2f\n", tr3WklyPayRate);
        //print annual salary
        System.out.printf("Annual salary: $%.2f\n", tr3AnnualSalary);
        //print tax deducted
        System.out.printf("Tax (5%%): $%.2f\n", tr3TaxDeduct);
        //print net income 
        System.out.printf("Net Income: $%.2f\n", tr3NetIncome);
        //print average rating
        System.out.printf("Average rating: %.2f\n", tr3AvgRating);
        System.out.println("");


        //output the members information

        //member #1
        System.out.println("MEMBERS INFORMATION");
        System.out.println("----------------------------------------------------");
        System.out.println("Member #1: " + mem1FirstName + " " + mem1LastName); 
        System.out.println("Age in 2026: " + mem1Agein2026);
        System.out.printf("BMI: %.2f\n", mem1BMI);
        System.out.printf("Yearly Workout Hours: %.2f\n", mem1AnnualWorkoutHours);
        System.out.println("");

        //member #2
        System.out.println("Member #2: " + mem2FirstName + " " + mem2LastName); 
        System.out.println("Age in 2026: " + mem2Agein2026);
        System.out.printf("BMI: %.2f\n", mem2BMI);
        System.out.printf("Yearly Workout Hours: %.2f\n", mem2AnnualWorkoutHours);
        System.out.println("");

        //member #3
        System.out.println("Member #3: " + mem3FirstName + " " + mem3LastName); 
        System.out.println("Age in 2026: " + mem3Agein2026);
        System.out.printf("BMI: %.2f\n", mem3BMI);
        System.out.printf("Yearly Workout Hours: %.2f\n", mem3AnnualWorkoutHours);
        System.out.println("");

        //output overall statistics
        System.out.println("OVERALL STATISTICS");
        System.out.println("----------------------------------------------------");
        System.out.printf("Total Annual Salary (all trainers): $%.2f\n", gymAnnualSalary);
        System.out.printf("Predicted Budget for 50 Trainers: $%.2f\n", gymPredictedSalary50tr);
        System.out.printf("Average Member Weight: %.2f lb\n", gymAvgMemberWeight);
        System.out.printf("Average Member Height: %.2f in\n", gymAvgMemberHeight);



    }
}
