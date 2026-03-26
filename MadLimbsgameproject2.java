import java.util.Scanner;

public class MadLimbsgameproject2 {

    public static void main(String args[]) {
        {
            Scanner scanner = new Scanner(System.in);

            String adjective1;
            String noun1;
            String adjective2;
            String verb1;
            String adjective3;

            System.out.println("Enter an adjective :");
            adjective1 = scanner.nextLine();
            System.out.println("Enter an noun1 : ");
            noun1 = scanner.nextLine();
            System.out.println("Enter an adjective2 :");
            adjective2 = scanner.nextLine();
            System.out.println("Enter an Verb1 :");
            verb1 = scanner.nextLine();
            System.out.println("Enter an adjective3 :");
            adjective3 = scanner.nextLine();

            System.out.println("Today i Drank " + adjective1 + "At the cafe");
            System.out.println("There were also " + noun1 + "Availabe");
            System.out.println(noun1 + "Was/Were very" + adjective2 + "and" + verb1 );
            System.out.println("I was Verrrrrry" + adjective3 + ".");


            scanner.close();
        }
    }
}