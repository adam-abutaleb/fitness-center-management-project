import java.util.Scanner;

public class fitnessCenterManagementProject {
    public static void main(String[] args) {
        Scanner scnr = new Scanner(System.in);
        /*The following sections of code will be used to gather data and use it to manage a fitness center operations
        We will collect user inputs, conduct some processing, and produce an output for the user to analyze*/
        //FIXME create the same features as the previous part of the program, but using objects of the Trainer and Member classes  
        //There are no new features to be added that weren't in previous parts! :]      
        
        //gather the number of trainers and number of members
        int numberOfTrainers = 0;
        int numberOfMembers = 0;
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

        //create the array of objects based on user input
        Trainer[] trainerList = new Trainer[numberOfTrainers];
        Member[] memberList = new Member[numberOfMembers];
        
        System.out.println("");
        //populate the objects by collecting the trainer information
        for (int i = 0; i < numberOfTrainers; ++i) {
            trainerList[i] = new Trainer(); //create the object first
            System.out.println("Enter information for trainer " + (i+1) + ":" );
            System.out.print("First Name: ");
            trainerList[i].setFirstName(scnr.next());
            System.out.print("Last Name: ");
            trainerList[i].setLastName(scnr.next());
            //year of birth
            System.out.print("Year of birth: ");
            trainerList[i].setBirthYear(scnr.nextInt());
            //gender
            System.out.print("Gender (Male/Female): ");
            trainerList[i].setGender(scnr.next());
            //specialty
            System.out.print("Specialty (Strength, Cardio, Yoga, or Rehab): ");
            trainerList[i].setSpecialty(scnr.next());
            //weekly training hours
            System.out.print("Weekly training hours: ");
            trainerList[i].setWklyTrainingHours(scnr.nextDouble());
            //hourly pay rate
            System.out.print("Hourly pay rate: ");
            trainerList[i].setHourlyPayRate(scnr.nextDouble());
            //certfication
            System.out.print("Is trainer " + (i+1) + " certified? (Yes/No): ");
            trainerList[i].setCertification(scnr.next());
            System.out.println("");
        }

        

        //populate the objects by collecting the member information
        for (int i = 0; i < numberOfMembers; ++i) {
            memberList[i] = new Member(); //create the object first
            System.out.println("Enter information for member " + (i+1) + ":"); 
            System.out.print("First Name: ");
            memberList[i].setFirstName(scnr.next());
            System.out.print("Last Name: ");
            memberList[i].setLastName(scnr.next());
            //year of birth
            System.out.print("Year of birth: ");
            memberList[i].setBirthYear(scnr.nextInt());
            //gender
            System.out.print("Gender (Male/Female): ");
            memberList[i].setGender(scnr.next());
            //phone number
            System.out.print("Phone number: ");
            memberList[i].setPhoneNumber(scnr.next());
            //weight (lb)
            System.out.print("Weight (lb): ");
            memberList[i].setWeight(scnr.nextDouble());
            //height (inches)
            System.out.print("Height (inches): ");
            memberList[i].setHeight(scnr.nextInt());
            //wkly workout hours
            System.out.print("Weekly workout hours: ");
            memberList[i].setWklyWorkoutHours(scnr.nextDouble());
            System.out.println("");
        }

        //gather the ratings of members for each trainer using a 2-d array
        double [][] trainersRatings = new double[numberOfMembers][numberOfTrainers];
        for (int m = 0; m < numberOfMembers; ++m) {
            System.out.println("Enter ratings by member " + (m+1) + " (1-5): ");
            for (int t = 0; t < numberOfTrainers; ++t) {
                System.out.print("Rating for trainer " + (t+1) + ": ");
                trainersRatings[m][t] = scnr.nextDouble();
                /*this approach stores each rating by storing which member gave the rating in the row, and putting
                 the rating of the trainer in the corresponding column */
            }
            System.out.println("");
        }

        //calculate the average trainer ratings
        double[] trainerAvgRatings = new double[numberOfTrainers];
        for (int t = 0; t < numberOfTrainers; ++t) {
            double total = 0; //adds all ratings to a temporary variable
            for (int m = 0; m < numberOfMembers; ++m) {
                total = total + trainersRatings[m][t];
            }
            //find the average
            trainerAvgRatings[t] = total/numberOfMembers;
        }


       
        System.out.println("TRAINERS INFORMATION");
        System.out.println("----------------------------------------------------");
        //call the method for each object inside the array
        //i is used as an index to know which trainer to print
        for (int i = 0; i < numberOfTrainers; ++i) {
            trainerList[i].outputTrainerInformation(i+1, trainerAvgRatings[i]);
        }

        //repeat this process to output members' info
        System.out.println("MEMBERS INFORMATION");
        System.out.println("----------------------------------------------------");
        for (int i = 0; i < numberOfMembers; ++i) {
            memberList[i].outputMemberInformation(i+1);
        }

        /*All information has been stored using classes and outputted in proper format
        This section will be for the calculation and output of the overall statistics */

        //calculate the overall statistics to be outputted
        
        //find the expected salary of 50 trainers and the total salary for all trainers
        double totalTrainersAnnualSalary = 0;
        double trainerPredictedSalary50tr = 0;
        for (int i = 0; i < numberOfTrainers; ++i) {
            //every iteration adds the next trainer to the total
            totalTrainersAnnualSalary = (52 * trainerList[i].getWklyTrainingHours() * trainerList[i].getHourlyPayRate()) + totalTrainersAnnualSalary;
        } trainerPredictedSalary50tr = (totalTrainersAnnualSalary/numberOfTrainers) * 50;
        
        
        //avg member weights and heights
        double memberAvgHeight = 0;
        double memberAvgWeight = 0;
        for (int i = 0; i < numberOfMembers; ++i) {
            memberAvgHeight = memberList[i].getHeight() + memberAvgHeight;
            memberAvgWeight = memberList[i].getWeight() + memberAvgWeight;
            //right now, these variables memberAvg are just holding the total weight and the total height
        } memberAvgHeight = memberAvgHeight/numberOfMembers;
        memberAvgWeight = memberAvgWeight/numberOfMembers;

        
        //output the overall staistics section
        //output overall statistics
        System.out.println("OVERALL STATISTICS");
        System.out.println("----------------------------------------------------");
        System.out.printf("Total Annual Salary (all trainers): $%.2f\n", totalTrainersAnnualSalary);
        System.out.printf("Predicted Budget for 50 Trainers: $%.2f\n", trainerPredictedSalary50tr);
        System.out.printf("Average Member Weight: %.2f lb\n", memberAvgWeight);
        System.out.printf("Average Member Height: %.2f in\n", memberAvgHeight);
        System.out.println("");



       
        //find the highest salary and lowest salary
        double highestSalary = 0;
        double lowestSalary = 1000000000;
        String highestPaidTrainer = "";
        String lowestPaidTrainer = "";

        for (int i = 0; i < numberOfTrainers; ++i) {
            if (trainerList[i].getAnnualSalary() > highestSalary) {
                highestSalary = trainerList[i].getAnnualSalary();
                highestPaidTrainer = trainerList[i].getFirstName() + " " + trainerList[i].getLastName();
            }
            if (trainerList[i].getAnnualSalary() < lowestSalary) {
                lowestSalary = trainerList[i].getAnnualSalary(); 
                lowestPaidTrainer = trainerList[i].getFirstName() + " " + trainerList[i].getLastName();
            }
        }

        //output the results of overtime pay 
        //the calculations for each trainers' overtime pay is done inside a member method
        System.out.println("Trainer Weekly Pay with Overtime: ");
        for (int i = 0; i < numberOfTrainers; ++i) {
            System.out.printf("Trainer #%d weekly pay: $%.2f\n", (i+1), trainerList[i].calculateOvertimePay());
        } System.out.println("");
        //output the results of highest and lowest salaires
        System.out.printf("Highest Salary: $%.2f", highestSalary);
        System.out.println(", Trainer: " + highestPaidTrainer);
        System.out.printf("Lowest Salary: $%.2f", lowestSalary);
        System.out.println(", Trainer: " + lowestPaidTrainer);
        System.out.println("");

        //find trainers with yoga specialty
        //the output will also be done inside the branching and looping
        System.out.println("Yoga Trainers:");
        int count = 0;
        for (int i = 0; i < numberOfTrainers; ++i) {
            String specialty = trainerList[i].getSpecialty();
            specialty = Character.toUpperCase(specialty.charAt(0)) + specialty.substring(1).toLowerCase();
            if (specialty.equals("Yoga")) {
                System.out.println(trainerList[i].getFirstName() + " " + trainerList[i].getLastName());
                count++;
            }
        } if (count == 0) {
            System.out.println("There are no trainers with specialty: Yoga");
        } System.out.println("");


        //give members classifications for activity level and BMI classification
        //print memberBMIClassification
        System.out.println("Member BMI Status:");
        for (int i = 0; i < numberOfMembers; ++i) {
            System.out.println("Member #" + (i+1) + ": " + memberList[i].getBMIClassification());
        } System.out.println("");
        
        //outputting member activity levels
        for (int i = 0; i < numberOfMembers; ++i) {
            System.out.println("Member #" + (i+1) + ": " + memberList[i].getActivityLevelClassification());
        } System.out.println("");

        //output trainer quality of servie
        for (int i = 0; i < numberOfTrainers; ++i) {
            System.out.println("Trainer #" + (i+1) + ": " + trainerList[i].getTrainerServiceQuality(trainerAvgRatings[i]));
        } System.out.println("");

        //check bonus eligibility
        int bonusCount = 0;
        System.out.println("Bonus Eligibility:");
        for (int i = 0; i < numberOfTrainers; ++i) {
            if (trainerAvgRatings[i] >= 4.8) {
                //if this statement is true, the bonus eligible trainer is also printed
                System.out.println(trainerList[i].getFirstName() + " " + trainerList[i].getLastName());
                ++bonusCount;
            }
         } //have a print statement even if no trainers are bonus eligible 
        if (bonusCount == 0) {
            System.out.println("No trainers are currently eligible for bonus.");
        } System.out.println("");


      
        System.out.println("Trainers sorted from highest to lowest based off ratings:");
        //sort the trainers by average rating using bubble sorting
        for (int i = 0; i < (numberOfTrainers - 1); ++i) {
            for (int j = 0; j < (numberOfTrainers - i - 1); ++j) {
                if (trainerAvgRatings[j] < trainerAvgRatings[j+1]) {
                    //swap ratings
                    double temp = trainerAvgRatings[j];
                    trainerAvgRatings[j] = trainerAvgRatings[j+1];
                    trainerAvgRatings[j+1] = temp;

                    //swap trainers
                    Trainer tempTrainer = trainerList[j];
                    trainerList[j] = trainerList[j+1];
                    trainerList[j+1] = tempTrainer;
                }
            }
        }
        //output the formatted array
        for (int i = 0; i < numberOfTrainers; ++i) {
            System.out.printf("Trainer #%d %s %s %.2f\n", i+1, trainerList[i].getFirstName(), trainerList[i].getLastName(), trainerAvgRatings[i]);
        }


        




       






    }
}


        
       