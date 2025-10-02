import java.util.Scanner;

class PartyAffiliation {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("--- Party Affiliation Selector ---");
        System.out.println("Please enter the first letter of your party affiliation:");
        System.out.println("D for Democrat");
        System.out.println("R for Republican");
        System.out.println("I for Independent");
        System.out.print("Your choice: ");
        String choice = scanner.next().toUpperCase();
        String resultMessage = "";

        if (choice.equals("D")) {
            resultMessage = "You get a Democratic Donkey.";
        } else if (choice.equals("R")) {
            resultMessage = "You get a Republican Elephant.";
        } else if (choice.equals("I")) {
            resultMessage = "You get an Independent Person.";
        } else {
            resultMessage = "You entered " + choice + ". You get an Other.";
        }


        System.out.println(resultMessage);

        scanner.close();
    }
}