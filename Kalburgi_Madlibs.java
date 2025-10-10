import java.util.Scanner;

public class Kalburgi_Madlibs {
    public static void main(String[] args) {
        // Enter story with [] around the object
        String storyTemplate = "The corridor is quiet except for the flicker of torchlight against the stone walls. You adjust your [object] and glance at Hermione Granger, who’s already scanning the shadows. She leans in and says, Snape’s nearby. If we don’t reach the [location] soon, we’ll lose our chance. You nod and start moving, the air around you thick and [adjective]. Every step echoes louder than it should. Halfway down the hall, a [creature] emerges from behind a tapestry, its eyes locked on you. You react instantly, shouting [exclamation]! and casting [spell] . Your wand glows [color] as the spell hits, sending sparks across the floor. The creature stumbles and vanishes  into smoke. Hermione lowers her wand, her expression a mix of [emotion] and relief. Then, with a soft thud, a [unexpectedObject] drops from the ceiling and rolls to your feet. You both stare at it, unsure whether to laugh or run. The director calls Cut, but no one moves. For a moment, it feels like the magic didn't stop with the scene.";

        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Please provide word:");
        System.out.println("--------------------------------------------------");

        int startBracket;
        // Starts loop when First Bracket is found
        while ((startBracket = storyTemplate.indexOf("[")) != -1) {
            
            int endBracket = storyTemplate.indexOf("]", startBracket);
            // Error handling if no end bracket is foun
            if (endBracket == -1) {
                System.out.println("Error");
                break;
            }
            // Creates a variable to store the Prompt
            String placeholder = storyTemplate.substring(startBracket + 1, endBracket);

            String prompt = placeholder.substring(0, 1).toUpperCase() + placeholder.substring(1);
            // Outputs the prompt
            System.out.print("Enter a " + prompt + ": ");
            
            String Input = scanner.nextLine();
            // Takes everything before the start bracket and everything after the end bracket and concatenates the Input between the two
            storyTemplate = storyTemplate.substring(0, startBracket) +
                            Input +
                            storyTemplate.substring(endBracket + 1);
        }

        scanner.close();

        System.out.println("\n--- Completed Story ---\n");
        // Prints Final story
        System.out.println(storyTemplate);
    }
}
