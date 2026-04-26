import java.util.Scanner;

public class fitnessCenterManagementProject {
    public static void main(String[] args) {
        Scanner scnr = new Scanner(System.in);
        /*The following sections of code will be used to gather data and use it to manage a fitness center operations
        We will collect user inputs, conduct some processing, and produce an output for the user to analyze*/
        //FIXME create the same features as the previous part of the program, but using objects of the Trainer and Member classes  
        //There are no new features to be added! :]      
        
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
    }
}


        
       