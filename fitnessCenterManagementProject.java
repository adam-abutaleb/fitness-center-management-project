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
        double[] trainerAnnualSalary = new double[100];
        double[] trainerWeeklySalary = new double[100];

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
            } else if (numberOfTrainers < 1) {
                System.out.println("Enter more than 0 trainers.");
            }
        }
        while (numberOfMembers > 100 || numberOfMembers < 1) {
            System.out.print("Enter the number of members: ");
            numberOfMembers = scnr.nextInt();
            if (numberOfMembers > 100) {
                System.out.println("Too many members inputted, input a number equal to or less than 100.");
            } else if (numberOfMembers < 1) {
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
        //populate weekly and annual salary for each trainer
        for (int i = 0; i < numberOfTrainers; ++i) {
            trainerAnnualSalary[i] = trainersHourlyPayRate[i] * trainersWklyTrainingHours[i] * 52;
            trainerWeeklySalary[i] = trainersWklyTrainingHours[i] * trainersHourlyPayRate[i];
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
            System.out.printf("Weekly pay: $%.2f\n", trainerWeeklySalary[i]);
            //print annual salary
            System.out.printf("Annual salary: $%.2f\n", trainerAnnualSalary[i]);
            //print tax deducted
            System.out.printf("Tax (5%%): $%.2f\n", (0.05 * trainerAnnualSalary[i]));
            //print net income 
            System.out.printf("Net Income: $%.2f\n", (trainerAnnualSalary[i] - (0.05 * trainerAnnualSalary[i])));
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
        double totalTrainersAnnualSalary = 0;
        double trPredictedSalary50tr = 0;
        for (int i = 0; i < numberOfTrainers; ++i) {
            //every iteration adds the next trainer to the total
            totalTrainersAnnualSalary = (52*trainersWklyTrainingHours[i]*trainersHourlyPayRate[i]) + totalTrainersAnnualSalary;
        } trPredictedSalary50tr = (totalTrainersAnnualSalary/numberOfTrainers) * 50;
        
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
        System.out.printf("Total Annual Salary (all trainers): $%.2f\n", totalTrainersAnnualSalary);
        System.out.printf("Predicted Budget for 50 Trainers: $%.2f\n", trPredictedSalary50tr);
        System.out.printf("Average Member Weight: %.2f lb\n", memberAvgWeight);
        System.out.printf("Average Member Height: %.2f in\n", memberAvgHeight);
        System.out.println("");

        //part one of project now optomized to run using for loops and arrays
        
        
        //trainer classifications
        //calculate staff members pay with overtime
        double[] trainerOvertimePay = new double[100];
        for (int i = 0; i < numberOfTrainers; ++i) {
            if (trainersWklyTrainingHours[i] <= 40) {
                trainerOvertimePay[i] = trainersWklyTrainingHours[i] * trainersHourlyPayRate[i];
            } else {
                trainerOvertimePay[i] = (40 * trainersHourlyPayRate[i]) + ((trainersWklyTrainingHours[i] - 40) * 1.5 * trainersHourlyPayRate[i]);
            }
        }  

        //find the highest salary and lowest salary
        double highestSalary = 0;
        double lowestSalary = 1000000000;
        String highestPaidTrainer = "";
        String lowestPaidTrainer = "";
        
        for (int i = 0; i < numberOfTrainers; ++i) {
            if (trainerAnnualSalary[i] > highestSalary) {
                highestSalary = trainerAnnualSalary[i];
                highestPaidTrainer = trainerFirstNames[i] + " " + trainerLastNames[i];
            }
            if (trainerAnnualSalary[i] < lowestSalary) {
                lowestSalary = trainerAnnualSalary[i];
                lowestPaidTrainer = trainerFirstNames[i] + " " + trainerLastNames[i];
            }
        }
        


        //output the results of overtime
        System.out.println("Trainer Weekly Pay with Overtime: ");
        for (int i = 0; i < numberOfTrainers; ++i) {
            System.out.printf("Trainer #%d weekly pay: $%.2f%n", i+1, trainerOvertimePay[i]);
        } 
        System.out.println("");
        //output the results of highest and lowest salaires
        System.out.printf("Highest Salary: $%.2f", highestSalary);
        System.out.println(", Trainer: " + highestPaidTrainer);
        System.out.printf("Lowest Salary: $%.2f", lowestSalary);
        System.out.println(", Trainer: " + lowestPaidTrainer);
        System.out.println("");
        //find the trainers with yoga specialty
        System.out.println("Yoga Trainers:");
        int count = 0;
        for (int i = 0; i < numberOfTrainers; ++i) {
            trainerSpecialties[i] = Character.toUpperCase(trainerSpecialties[i].charAt(0)) + trainerSpecialties[i].substring(1).toLowerCase();
            if (trainerSpecialties[i].equals("Yoga")) {
                System.out.println(trainerFirstNames[i] + " " + trainerLastNames[i]);
                count++;
            } 
        } if (count == 0) {
                System.out.println("There are no trainers with specialty: Yoga");
            }
        System.out.println("");

        
        
        
        //member classifications
        String[] memberBMIClass = new String[100];
        String[] membersWorkoutLevel = new String[100];
        for (int i = 0; i < numberOfMembers; ++i) {
            if (memberBMIs[i] < 18.5) {
                memberBMIClass[i] = ("Underweight");
            } else if (memberBMIs[i] < 25) {
                memberBMIClass[i] = ("Healthy");
            } else if (memberBMIs[i] < 30) {
                memberBMIClass[i] = ("Overweight");
            } else {
                memberBMIClass[i] = ("Obese");
            } //do the weekly workout hours classification in the same loop because why not
            
            if (memberWklyWorkoutHours[i] < 1.0) {
                membersWorkoutLevel[i] = ("Sedentary");
            } else if (memberWklyWorkoutHours[i] < 4.0) {
                membersWorkoutLevel[i] = ("Moderately Active");
            } else {
                membersWorkoutLevel[i] = ("Highly Active");
            }
        }
        //output the results of branching checks for member classification of BMI and activity level
        System.out.println("Member BMI Status:");
        for (int i = 0; i < numberOfMembers; ++i) {
            System.out.println("Member #" + (i+1) + ": " + memberBMIClass[i]);
        } System.out.println("");
        for (int i = 0; i < numberOfMembers; ++i) {
            System.out.println("Member #" + (i+1) + ": " + membersWorkoutLevel[i]);
        } System.out.println("");

        //run the branching for Trainer Service Quality
        for (int i = 0; i < numberOfTrainers; ++i) {
            if (trainerAvgRatings[i] < 3.0) {
                System.out.println("Trainer #" + (i+1) + ": Poor Service");
            } else if (trainerAvgRatings[i] < 5.0) {
                System.out.println("Trainer #" + (i+1) + ": Good Service");
            } else {
                System.out.println("Trainer #" + (i+1) + ": Excellent Service");
            }
        } System.out.println("");
        //check bonus eligibility
        int bonusCount = 0;
        System.out.println("Bonus eligibility:");
        for (int i = 0; i < numberOfTrainers; ++i) {
            if (trainerAvgRatings[i] >= 4.8) {
                System.out.println(trainerFirstNames[i] + " " + trainerLastNames[i]);
                bonusCount++;
            }
        } //check to see if there are no trainers eligilibe
        if (bonusCount == 0) {
            System.out.println("No trainers are currently eligible for bonus.");
        } System.out.println("");
        
        
        System.out.println("Trainers sorted from highest to lowest based off ratings:");
        //sort the trainers by average rating using bubble sorting
        for (int i = 0; i < (numberOfTrainers - 1); ++i) {
            for (int j = 0; j < (numberOfTrainers - i - 1); ++j) {
                if (trainerAvgRatings[j] < trainerAvgRatings[j+1]) {
                    double temp = trainerAvgRatings[j];
                    trainerAvgRatings[j] = trainerAvgRatings[j+1];
                    trainerAvgRatings[j+1] = temp;
                }
            }
        }
        //output the formatted array
        for (int i = 0; i < numberOfTrainers; ++i) {
            System.out.printf("Trainer #%d %s %s %.2f\n", i+1, trainerFirstNames[i], trainerLastNames[i], trainerAvgRatings[i]);

        }
        
        
        
    
        
    
    
    
    }
}
        

        

        