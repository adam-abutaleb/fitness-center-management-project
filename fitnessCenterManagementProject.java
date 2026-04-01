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
        //find weekly pay including overtime hours
        double tr1WklyPayRate = tr1WklyTrainingHours * tr1HourlyPayRate;
        double tr1WeeklySalaryWithOvertime;
        if (tr1WklyTrainingHours <= 40) {
            tr1WeeklySalaryWithOvertime = tr1WklyPayRate;
        } else {
            tr1WeeklySalaryWithOvertime = (40 * tr1HourlyPayRate) + ((tr1WklyTrainingHours - 40) * 1.5 * tr1HourlyPayRate);
        }
        //find anual salary
        double tr1AnnualSalary = tr1WeeklySalaryWithOvertime * 52;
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
        //find weekly pay including overtime hours
        double tr2WklyPayRate = tr2WklyTrainingHours * tr2HourlyPayRate;
        double tr2WeeklySalaryWithOvertime;
        if (tr2WklyTrainingHours <= 40) {
            tr2WeeklySalaryWithOvertime = tr2WklyPayRate;
        } else {
            tr2WeeklySalaryWithOvertime = (40 * tr2HourlyPayRate) + ((tr2WklyTrainingHours - 40) * 1.5 * tr2HourlyPayRate);
        }
        //find anual salary
        double tr2AnnualSalary = tr2WeeklySalaryWithOvertime * 52;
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
         //find weekly pay including overtime hours
        double tr3WklyPayRate = tr3WklyTrainingHours * tr3HourlyPayRate;
        double tr3WeeklySalaryWithOvertime;
        if (tr3WklyTrainingHours <= 40) {
            tr3WeeklySalaryWithOvertime = tr3WklyPayRate;
        } else {
            tr3WeeklySalaryWithOvertime = (40 * tr3HourlyPayRate) + ((tr3WklyTrainingHours - 40) * 1.5 * tr3HourlyPayRate);
        }
        //find anual salary
        double tr3AnnualSalary = tr3WeeklySalaryWithOvertime * 52;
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
        System.out.println("");


        //Adding in all output sections that are from part 2
        System.out.println("For the following staff members and patients:");
        System.out.println("Trainer Weekly Pay with Overtime:");
        System.out.println("Trainer #1 weekly pay: $" + tr1WeeklySalaryWithOvertime);
        System.out.println("Trainer #2 weekly pay: $" + tr2WeeklySalaryWithOvertime);
        System.out.println("Trainer #3 weekly pay: $" + tr3WeeklySalaryWithOvertime);
        System.out.println("");
        
        //highest salaries by checking each salary and comparing it
        if (tr1AnnualSalary > tr2AnnualSalary && tr1AnnualSalary > tr3AnnualSalary) {
            System.out.println("Highest salary: $" + tr1AnnualSalary + ", Trainer: " + tr1FirstName + " " + tr1LastName);
        } else if (tr2AnnualSalary > tr1AnnualSalary && tr2AnnualSalary > tr3AnnualSalary) {
            System.out.println("Highest salary: $" + tr2AnnualSalary + ", Trainer: " + tr2FirstName + " " + tr2LastName);
        } else {
            System.out.println("Highest salary: $" + tr3AnnualSalary + ", Trainer: " + tr3FirstName + " " + tr3LastName);   
        }
        //lowest salaries by checking each salary and comparing it
        if (tr1AnnualSalary < tr2AnnualSalary && tr1AnnualSalary < tr3AnnualSalary) {
            System.out.println("Lowest salary: $" + tr1AnnualSalary + ", Trainer: " + tr1FirstName + " " + tr1LastName);
        } else if (tr2AnnualSalary < tr1AnnualSalary && tr2AnnualSalary < tr3AnnualSalary) {
            System.out.println("Lowest salary: $" + tr2AnnualSalary + ", Trainer: " + tr2FirstName + " " + tr2LastName);
        } else {
            System.out.println("Lowest salary: $" + tr3AnnualSalary + ", Trainer: " + tr3FirstName + " " + tr3LastName);   
        }
        //printing trainers with yoga specialty
        //make sure the first letter is uppercase so the check for exact match yoga will give accurate results
        tr1Specialty = Character.toUpperCase(tr1Specialty.charAt(0)) + tr1Specialty.substring(1);
        tr2Specialty = Character.toUpperCase(tr2Specialty.charAt(0)) + tr2Specialty.substring(1);
        tr3Specialty = Character.toUpperCase(tr3Specialty.charAt(0)) + tr3Specialty.substring(1);
        System.out.println("");
        System.out.println("Yoga Trainers:");
        if (tr1Specialty.equals("Yoga")) {
            System.out.println(tr1FirstName + " " + tr1LastName);
        } 
        if (tr2Specialty.equals("Yoga")) {
            System.out.println(tr2FirstName + " " + tr2LastName);
        } 
        if (tr3Specialty.equals("Yoga")) {
            System.out.println(tr3FirstName + " " + tr3LastName);
        } 
        if (!tr1Specialty.equals("Yoga") && !tr2Specialty.equals("Yoga") && !tr3Specialty.equals("Yoga")) {
            System.out.println("No trainers with yoga specialty");
        }
        //member branch statement checks
        //check members' BMI status
        System.out.println("");
        System.out.println("Member BMI Status:");
        if (mem1BMI < 18.5) {
            System.out.println("Member #1: Underweight");
        } else if (18.5 < mem1BMI && mem1BMI < 25 ) {
            System.out.println("Member #1: Healthy");
        } else if (25 < mem1BMI && mem1BMI < 30) {
            System.out.println("Member #1: Overweight");
        } else if (mem1BMI > 30) {
            System.out.println("Member #1: Obese");
        }
        //repeat for members 2 and 3
        if (mem2BMI < 18.5) {
            System.out.println("Member #2: Underweight");
        } else if (18.5 < mem2BMI && mem2BMI < 25 ) {
            System.out.println("Member #2: Healthy");
        } else if (25 < mem2BMI && mem2BMI < 30) {
            System.out.println("Member #2: Overweight");
        }  else if (mem2BMI > 30) {
            System.out.println("Member #2: Obese");
        }
        if (mem3BMI < 18.5) {
            System.out.println("Member #3: Underweight");
        } else if (18.5 < mem3BMI && mem3BMI < 25 ) {
            System.out.println("Member #3: Healthy");
        } else if (25 < mem3BMI && mem3BMI < 30) {
            System.out.println("Member #3: Overweight");
        }  else if (mem3BMI > 30) {
            System.out.println("Member #3: Obese");
        }
        System.out.println("");
        //print the member activity levels
        System.out.println("Member Activity Level:");
        if (mem1WklyWorkoutHours < 1.0) {
            System.out.println("Member #1: Sedentary");
        } else if (mem1WklyWorkoutHours > 1.0 && mem1WklyWorkoutHours < 4.0) {
            System.out.println("Member #1: Moderatlely Active");
        } else if (mem1WklyWorkoutHours > 4.0) {
            System.out.println("Member #1: Highly Active");
        }
        //member 2 and 3
        if (mem2WklyWorkoutHours < 1.0) {
            System.out.println("Member #2: Sedentary");
        } else if (mem2WklyWorkoutHours > 1.0 && mem2WklyWorkoutHours < 4.0) {
            System.out.println("Member #2: Moderatlely Active");
        } else if (mem2WklyWorkoutHours > 4.0) {
            System.out.println("Member #2: Highly Active");
        }
        if (mem3WklyWorkoutHours < 1.0) {
            System.out.println("Member #3: Sedentary");
        } else if (mem3WklyWorkoutHours > 1.0 && mem3WklyWorkoutHours < 4.0) {
            System.out.println("Member #3: Moderatlely Active");
        } else if (mem3WklyWorkoutHours > 4.0) {
            System.out.println("Member #3: Highly Active");
        }
        System.out.println("");
        //check trainers' average ratings and give them grades
        System.out.println("Trainer Service Quality:");
        if (tr1AvgRating >= 5.0) {
            System.out.println("Trainer #1: Excellent Service");
        } else if (3.0 < tr1AvgRating && tr1AvgRating < 5.0) {
            System.out.println("Trainer #1: Good Service");
        } else {
            System.out.println("Trainer #1: Poor Service");
        }
        //trainer 2 and 3 
        if (tr2AvgRating >= 5.0) {
            System.out.println("Trainer #2: Excellent Service");
        } else if (3.0 < tr2AvgRating && tr2AvgRating < 5.0) {
            System.out.println("Trainer #2: Good Service");
        } else {
            System.out.println("Trainer #2: Poor Service");
        }
        
        if (tr3AvgRating >= 5.0) {
            System.out.println("Trainer #3: Excellent Service");
        } else if (3.0 < tr3AvgRating && tr3AvgRating < 5.0) {
            System.out.println("Trainer #3: Good Service");
        } else {
            System.out.println("Trainer #3: Poor Service");
        }
        System.out.println("");
        System.out.println("Bonus Eligibility:");
        if (tr1AvgRating >= 4.8) {
            System.out.println("Trainer #1: " + tr1FirstName + " " + tr1LastName);
        }
        //tr2, tr3
        if (tr2AvgRating >= 4.8) {
            System.out.println("Trainer #2: " + tr2FirstName + " " + tr2LastName);
        }
        if (tr3AvgRating >= 4.8) {
            System.out.println("Trainer #3: " + tr3FirstName + " " + tr3LastName);
        }
        if (tr1AvgRating < 4.8 && tr2AvgRating < 4.8 && tr3AvgRating < 4.8) {
            System.out.println("No trainers are currently eligible for bonus.");
        }



    }
}
