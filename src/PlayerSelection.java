import java.util.Scanner;

public class PlayerSelection {
    public static void main(String[] args) {
        String name;
        int age;
        double height;
        double weight;
        int jerseyNumber;

        Scanner userInput = new Scanner(System.in);

        System.out.println("-------Enter player details-------");

        System.out.println("Player Name: ");
        name = userInput.nextLine();

        System.out.println("Player age: ");
        age = userInput.nextInt();

        System.out.println("Player height (in meters): ");
        height = userInput.nextDouble();

        System.out.println("Player weight (in pounds): ");
        weight = userInput.nextDouble();

        System.out.println("Player's jersey number: ");
        jerseyNumber = userInput.nextInt();


        // Convert height and weight to cm and kg
        final double pound = 0.45359237;
        final double meter = 100;

        double newKg;
        double newCm;

        newKg = pound * weight;
        newCm = height * meter;

        int finalKg = (int) newKg;
        int finalCm = (int) newCm;


        // Check if the player is eligible to play or not
        Boolean eligibility;

        if(age >= 18 && age <= 35 && finalKg <= 90){
            eligibility = Boolean.TRUE;
        }else{
            eligibility = Boolean.FALSE;
        }


        // Player category identification
        String category;

        if (age < 20){
            category = "Rising Star";
        } else if (20 <= age && age <= 30) {
            category = "Prime Player";
        } else {
            category = "Veteran";
        }


        // Player position
        String playerPosition;

        switch (jerseyNumber){
            case 1:
                playerPosition = "Goalkeeper";
                break;
            case 2, 5:
                playerPosition = "Defender";
                break;
            case 6, 8:
                playerPosition = "Midfielder";
                break;
            case 7, 11:
                playerPosition = "Winger";
                break;
            case 9:
                playerPosition = "Striker";
                break;
            case 10:
                playerPosition = "Playmaker";
                break;
            default:
                playerPosition = "Unknown";
                break;
        }


        // Attacker status
        Boolean isAttacker;

        switch (jerseyNumber){
            case 7, 9, 10, 11:
                isAttacker = Boolean.TRUE;
                break;
            default:
                isAttacker = Boolean.FALSE;
                break;
        }


        // Lineup decision
        String lineupDecision = "";

        if (20 <= age && age <= 30){
            if (finalKg < 80){
                lineupDecision = "In Starting Lineup";
            }else{
                lineupDecision = "On Bench";
            }
        }


        // Final decision whether player is playing or not
        String finalDecision = "";

        if (20 <= age && age <= 30){
            if (finalKg < 80){
                finalDecision = "Play";
            }else{
                finalDecision = "Rest";
            }
        }


        // Print out player report

        System.out.println("-----PLAYER REPORT-----");
        System.out.println("Player name: " + name);
        System.out.println("Age - " + age + " (" + category + ")");
        System.out.println("Height: " + finalCm + " cm");
        System.out.println("Weight (in kilograms): " + finalKg +" kg");
        System.out.println("Jersey Number: " + jerseyNumber);
        System.out.println("Position: " + playerPosition);
        System.out.println("Attacker jersey: " + isAttacker);
        System.out.println("Eligible?: " + eligibility);
        System.out.println("Lineup Decision: " + lineupDecision);
        System.out.println("Final Decision: " + finalDecision);




    }
}
