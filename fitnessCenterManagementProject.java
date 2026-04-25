import java.util.Scanner;

public class fitnessCenterManagementProject {
    public static void main(String[] args) {
        Scanner scnr = new Scanner(System.in);
        /*The following sections of code will be used to gather data and use it to manage a fitness center operations
        We will collect user inputs, conduct some processing, and produce an output for the user to analyze*/
        //FIXME create the same features as this program, but using objects of the Trainer and Member classes        
        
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
        
        //unit testing
        memberList[0] = new Member();
        memberList[0].setFirstName("TEST");
        System.out.println(memberList[0].getFirstName());

        
        //populate the objects with their correct information
        for (int i = 0; i < numberOfMembers; ++i) {
            memberList[i] = new Member(); //create the object first
            System.out.println("Enter information for member " + (i+1) + ":"); //prompting for which member we are collecting data
            System.out.print("First Name: ");
            memberList[i].setFirstName(scnr.next());
            /*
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
            */
        }
    }
}


        
       