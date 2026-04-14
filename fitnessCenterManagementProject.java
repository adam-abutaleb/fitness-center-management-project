import java.util.Scanner;

public class fitnessCenterManagementProject {
    public static void main(String[] args) {
        Scanner scnr = new Scanner(System.in);

        
        /*The following sections of code will be used to gather data and use it to manage a fitness center operations
        We will collect user inputs, conduct some processing, and produce an output for the user to analyze*/

        //array decleration phase
        //arrays for trainers
        String[] trainerFirstNames = new String[100];
        String[] trainerLastNames = new String[100];
        int[] trainerBirthYears = new int[100];
        String[] trainerGenders = new String[100];
        String[] trainerSpecialties = new String[100];
        double[] trainersWklyTrainingHours = new double[100];
        double[] trainersHourlyPayRate = new double[100];
        String[] trainerCertifications = new String[100];

        //arrays for members
        String[] memberFirstNames = new String[100];
        String[] memberLastNames = new String[100];
        int [] memberBirthYears = new int[100];
        String[] memberGenders = new String[100];
        String[] memberPhoneNumbers = new String[100];
        double[] memberWeights = new double[100];
        int [] memberHeights = new int[100];
        double [] memberWklyWorkoutHours = new double[100];

        
        //gather the number of trainers and number of members
        int numberOfTrainers = 1000;
        int numberOfMembers = 1000;
        while (numberOfTrainers > 100 || numberOfTrainers < 1) {
            System.out.print("Enter the number of trainers: ");
            numberOfTrainers = scnr.nextInt();
            if (numberOfTrainers > 100) {
                System.out.println("Too many trainers inputted, input a number equal to or less than 100.");
            } if (numberOfTrainers < 1) {
                System.out.println("Enter more than 0 trainers.");
            }
        }
        while (numberOfMembers > 100 || numberOfMembers < 1) {
            System.out.print("Enter the number of members: ");
            numberOfMembers = scnr.nextInt();
            if (numberOfMembers > 100) {
                System.out.println("Too many members inputted, input a number equal to or less than 100.");
            } if (numberOfMembers < 1) {
                System.out.println("Enter more than 0 members.");
            }
        }
        
        System.out.println("");


        //this first loop will be responsible for collecting the input of  numTrainers' data
        for (int i = 0; i < numberOfTrainers; ++i) {
            System.out.println("Enter information for trainer " + (i+1) + ":"); //prompting for which trainer we are collecting data
            System.out.print("First Name: "); 
            trainerFirstNames[i] = scnr.next(); 
            System.out.print("Last Name: ");
            trainerLastNames[i] = scnr.next();
            //Stores the user name inputs into the array of first names and the array of last names
            //year of birth
            System.out.print("Year of birth: ");
            trainerBirthYears[i] = scnr.nextInt();
            //gender
            System.out.print("Gender (Male/Female): ");
            trainerGenders[i] = scnr.next();
            //specialty
            System.out.print("Specialty (Strength, Cardio, Yoga, or Rehab): ");
            trainerSpecialties[i] = scnr.next();
            //weekly training hours
            System.out.print("Weekly training hours: ");
            trainersWklyTrainingHours[i] = scnr.nextDouble();
            //hourly pay rate
            System.out.print("Hourly pay rate: ");
            trainersHourlyPayRate[i] = scnr.nextDouble();
            //certfication
            System.out.print("Is trainer " + (i+1) + " certified? (Yes/No): ");
            trainerCertifications[i] = scnr.next();
            System.out.println("");
        }
        

        //this second loop will be responsible for collecting the input of numMembers' data
        for (int i = 0; i < numberOfMembers; ++i) {
            System.out.println("Enter information for member " + (i+1) + ":"); //prompting for which member we are collecting data
            System.out.print("First Name: ");
            memberFirstNames[i] = scnr.next();
            System.out.print("Last Name: ");
            memberLastNames[i] = scnr.next();
            //year of birth
            System.out.print("Year of birth: ");
            memberBirthYears[i] = scnr.nextInt();
            //gender
            System.out.print("Gender (Male/Female): ");
            memberGenders[i] = scnr.next();
            //phone number
            System.out.print("Phone number: ");
            memberPhoneNumbers[i] = scnr.next();
            //weight (lb)
            System.out.print("Weight (lb): ");
            memberWeights[i] = scnr.nextDouble();
            //height (inches)
            System.out.print("Height (inches): ");
            memberHeights[i] = scnr.nextInt();
            //wkly workout hours
            System.out.print("Weekly workout hours: ");
            memberWklyWorkoutHours[i] = scnr.nextDouble();
            System.out.println("");
        }
        
    
        //this section of arrays and loops gathers the ratings of members for each trainer
        double [][] trainersRatings = new double[numberOfMembers][numberOfTrainers];
        for (int m = 0; m < numberOfMembers; ++m) {
            System.out.println("Enter ratings by member " + (m+1) + " (1-5): ");
            for (int t = 0; t < numberOfTrainers; ++t) {
                System.out.print("Rating for trainer " + (t+1) + ": ");
                trainersRatings[m][t] = scnr.nextInt();
            }
            System.out.println("");
        }

        //find the average rating of trainers
        double[] trainerAvgRatings = new double[100];

        for (int t = 0; t < numberOfTrainers; ++t) {
            double TOTAL = 0;
            for (int m = 0; m < numberOfMembers; ++m) {
                TOTAL = TOTAL + trainersRatings[m][t];
            }
            trainerAvgRatings[t] = (TOTAL/numberOfMembers);
        }
        

        /*now that all information has been collected and stored using arrays and loops,
        We must format and output all the information using arrays and loops */
        //in previous sections, calculations were made and stored in new variables
        //for this section, calculations will be made at the time of output to avoid incorrectly running the program
        
        System.out.println("TRAINERS INFORMATION");
        System.out.println("----------------------------------------------------");
        for (int i = 0; i < numberOfTrainers; ++i) {
            //print the name
            System.out.print("Trainer #" +(i+1) + ": " + trainerFirstNames[i] + " " + trainerLastNames[i] + " | ");
            //print specialty and certification
            System.out.println("Specialty: " + trainerSpecialties[i] + " | " + "Certified: " + trainerCertifications[i]);
            //print age in 2026
            System.out.println("Age in 2026: " + (2026 - trainerBirthYears[i]));
            //print weekly pay
            System.out.printf("Weekly pay: $%.2f\n", (trainersWklyTrainingHours[i] * trainersHourlyPayRate[i]));
            //print annual salary
            System.out.printf("Annual salary: $%.2f\n", (52*trainersWklyTrainingHours[i]*trainersHourlyPayRate[i]));
            //print tax deducted
            System.out.printf("Tax (5%%): $%.2f\n", (0.05*trainersWklyTrainingHours[i]*trainersHourlyPayRate[i]*52));
            //print net income 
            System.out.printf("Net Income: $%.2f\n", ((52*trainersWklyTrainingHours[i]*trainersHourlyPayRate[i])-(0.05*trainersWklyTrainingHours[i]*trainersHourlyPayRate[i]*52)));
            //print average rating
            System.out.printf("Average rating: %.2f\n", trainerAvgRatings[i]);
            System.out.println("");
        }

        //output member information

        double[] memberBMIs = new double[100];
        for (int i = 0; i < numberOfMembers; i++) {
            memberBMIs[i] = ((memberWeights[i]/Math.pow(memberHeights[i], 2)) * 703);
        }

        System.out.println("MEMBERS INFORMATION");
        System.out.println("----------------------------------------------------");
        for (int i = 0; i < numberOfMembers; ++i) {
            System.out.println("Member #" + (i+1) + ": " + memberFirstNames[i] + " " + memberLastNames[i]); 
            System.out.println("Age in 2026: " + (2026-memberBirthYears[i]));
            System.out.printf("BMI: %.2f\n", memberBMIs[i]);
            System.out.printf("Yearly Workout Hours: %.2f\n", (memberWklyWorkoutHours[i] * 52));
            System.out.println("");

        }

        //calculate the overall statistics to be outputted
        
        //find the expected salary of 50 trainers and the total salary for all trainers
        double trainersAnnualSalary = 0;
        double trPredictedSalary50tr = 0;
        for (int i = 0; i < numberOfTrainers; ++i) {
            //every iteration adds the next trainer to the total
            trainersAnnualSalary = (52*trainersWklyTrainingHours[i]*trainersHourlyPayRate[i]) + trainersAnnualSalary;
        } trPredictedSalary50tr = (trainersAnnualSalary/numberOfTrainers) * 50;
        
        //avg member weights and heights
        double memberAvgHeight = 0;
        double memberAvgWeight = 0;
        for (int i = 0; i < numberOfMembers; ++i) {
            memberAvgHeight = memberHeights[i] + memberAvgHeight;
            memberAvgWeight = memberWeights[i] + memberAvgWeight;
            //right now, these variables memberAvg are just holding the total weight and the total height
        } memberAvgHeight = memberAvgHeight/numberOfMembers;
        memberAvgWeight = memberAvgWeight/numberOfMembers;
        

        //output overall statistics
        System.out.println("OVERALL STATISTICS");
        System.out.println("----------------------------------------------------");
        System.out.printf("Total Annual Salary (all trainers): $%.2f\n", trainersAnnualSalary);
        System.out.printf("Predicted Budget for 50 Trainers: $%.2f\n", trPredictedSalary50tr);
        System.out.printf("Average Member Weight: %.2f lb\n", memberAvgWeight);
        System.out.printf("Average Member Height: %.2f in\n", memberAvgHeight);
        System.out.println("");

        //part one of project now optomized to run using for loops and arrays
        //FIXME implement all requirments of the second and third part of the project using loops and arrays

        
        
        //FIXME Outdated code that needs to be refactored for all sections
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
        System.out.printf("Trainer #1 Weekly Pay: $%.2f\n", tr1WeeklySalaryWithOvertime);
        System.out.printf("Trainer #2 Weekly Pay: $%.2f\n", tr2WeeklySalaryWithOvertime);
        System.out.printf("Trainer #3 Weekly Pay: $%.2f\n", tr3WeeklySalaryWithOvertime);

        System.out.println("");
        
        //highest salaries by checking each salary and comparing it
        if (tr1AnnualSalary >= tr2AnnualSalary && tr1AnnualSalary >= tr3AnnualSalary) {
            System.out.println("Highest salary: $" + tr1AnnualSalary + ", Trainer: " + tr1FirstName + " " + tr1LastName);
        } else if (tr2AnnualSalary >= tr1AnnualSalary && tr2AnnualSalary >= tr3AnnualSalary) {
            System.out.println("Highest salary: $" + tr2AnnualSalary + ", Trainer: " + tr2FirstName + " " + tr2LastName);
        } else if (tr3AnnualSalary >= tr1AnnualSalary && tr3AnnualSalary >= tr2AnnualSalary) {
            System.out.println("Highest salary: $" + tr3AnnualSalary + ", Trainer: " + tr3FirstName + " " + tr3LastName);   
        }
        //lowest salaries by checking each salary and comparing it
        if (tr1AnnualSalary <= tr2AnnualSalary && tr1AnnualSalary <= tr3AnnualSalary) {
            System.out.println("Lowest salary: $" + tr1AnnualSalary + ", Trainer: " + tr1FirstName + " " + tr1LastName);
        } else if (tr2AnnualSalary <= tr1AnnualSalary && tr2AnnualSalary <= tr3AnnualSalary) {
            System.out.println("Lowest salary: $" + tr2AnnualSalary + ", Trainer: " + tr2FirstName + " " + tr2LastName);
        } else if (tr3AnnualSalary <= tr1AnnualSalary && tr3AnnualSalary <= tr2AnnualSalary) {
            System.out.println("Lowest salary: $" + tr3AnnualSalary + ", Trainer: " + tr3FirstName + " " + tr3LastName);   
        }
        //printing trainers with yoga specialty
        //make sure the first letter is uppercase so the check for exact match yoga will give accurate results
        tr1Specialty = Character.toUpperCase(tr1Specialty.charAt(0)) + tr1Specialty.substring(1).toLowerCase();
        tr2Specialty = Character.toUpperCase(tr2Specialty.charAt(0)) + tr2Specialty.substring(1).toLowerCase();
        tr3Specialty = Character.toUpperCase(tr3Specialty.charAt(0)) + tr3Specialty.substring(1).toLowerCase();
        System.out.println("");
        System.out.println("Yoga Trainers:");
        if (tr1Specialty.equals("Yoga")) {
            System.out.println("Trainer #1: " + tr1FirstName + " " + tr1LastName);
        } 
        if (tr2Specialty.equals("Yoga")) {
            System.out.println("Trainer #2: " + tr2FirstName + " " + tr2LastName);
        } 
        if (tr3Specialty.equals("Yoga")) {
            System.out.println("Trainer #3: " + tr3FirstName + " " + tr3LastName);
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
        } else if (mem1BMI < 25.0) {
            System.out.println("Member #1: Healthy");
        } else if (mem1BMI < 30.0) {
            System.out.println("Member #1: Overweight");
        } else {
            System.out.println("Member #1: Obese");
        }
        //repeat for members 2 and 3
        if (mem2BMI < 18.5) {
            System.out.println("Member #2: Underweight");
        } else if (mem2BMI < 25.0) {
            System.out.println("Member #2: Healthy");
        } else if (mem2BMI < 30.0) {
            System.out.println("Member #2: Overweight");
        } else {
            System.out.println("Member #2: Obese");
        }
        if (mem3BMI < 18.5) {
            System.out.println("Member #3: Underweight");
        } else if (mem3BMI < 25.0) {
            System.out.println("Member #3: Healthy");
        } else if (mem3BMI < 30.0) {
            System.out.println("Member #3: Overweight");
        } else {
            System.out.println("Member #3: Obese");
        }
        System.out.println("");
        //print the member activity levels
        System.out.println("Member Activity Level:");
        if (mem1WklyWorkoutHours <= 1.0) {
            System.out.println("Member #1: Sedentary");
        } else if (mem1WklyWorkoutHours <= 4.0) {
            System.out.println("Member #1: Moderately Active");
        } else {
            System.out.println("Member #1: Highly Active");
        }
        //member 2 and 3
        if (mem2WklyWorkoutHours <= 1.0) {
            System.out.println("Member #2: Sedentary");
        } else if (mem2WklyWorkoutHours <= 4.0) {
            System.out.println("Member #2: Moderately Active");
        } else {
            System.out.println("Member #2: Highly Active");
        }
        if (mem3WklyWorkoutHours <= 1.0) {
            System.out.println("Member #3: Sedentary");
        } else if (mem3WklyWorkoutHours <= 4.0) {
            System.out.println("Member #3: Moderately Active");
        } else {
            System.out.println("Member #3: Highly Active");
        }
        System.out.println("");
        //check trainers' average ratings and give them grades
        System.out.println("Trainer Service Quality:");
        if (tr1AvgRating < 3.0) {
            System.out.println("Trainer #1: Poor Service");
        } else if (tr1AvgRating < 5.0) {
            System.out.println("Trainer #1: Good Service");
        } else {
            System.out.println("Trainer #1: Excellent Service");
        }
        //trainer 2 and 3 
        if (tr2AvgRating < 3.0) {
            System.out.println("Trainer #2: Poor Service");
        } else if (tr2AvgRating < 5.0) {
            System.out.println("Trainer #2: Good Service");
        } else {
            System.out.println("Trainer #2: Excellent Service");
        }
        
        if (tr3AvgRating < 3.0) {
            System.out.println("Trainer #3: Poor Service");
        } else if (tr3AvgRating < 5.0) {
            System.out.println("Trainer #3: Good Service");
        } else {
            System.out.println("Trainer #3: Excellent Service");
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
        System.out.println("");



    }
}
