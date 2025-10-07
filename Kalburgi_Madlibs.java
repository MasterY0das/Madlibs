import java.util.Scanner;

public class Kalburgi_Madlibs {
    public static void main(String[] args) {
        String storyTemplate = "The corridor is quiet except for the flicker of torchlight against the stone walls. You adjust your [object] and glance at Hermione Granger, who s already scanning the shadows.\n" +
                "She leans in and says, Snape s nearby. If we don t reach the [location] soon, we ll lose our chance. \n" +
                "You nod and start moving, the air around you thick and [adjective]. Every step echoes louder than it should.\n" +
                "Halfway down the hall, a [creature] emerges from behind a tapestry, its eyes locked on you.\n" +
                "You react instantly, shouting [exclamation]! and casting [spell] . Your wand glows [color] as the spell hits, sending sparks across the floor.\n" +
                "The creature stumbles and vanishes  into smoke. Hermione lowers her wand, her expression a mix of [emotion] and relief.\n" +
                "Then, with a soft thud, a [unexpectedObject] drops from the ceiling and rolls to your feet. You both stare at it, unsure whether to laugh or run.\n" +
                "The director calls Cut, but no one moves. For a moment, it feels like the magic didn't stop with the scene.";

        Scanner scanner = new Scanner(System.in);
        
        System.out.println("--- Welcome to the Mad Libs Wizarding Adventure! ---");
        System.out.println("Please provide words for the following categories:");
        System.out.println("--------------------------------------------------");

        int startBracket;

        while ((startBracket = storyTemplate.indexOf("[")) != -1) {
            
            int endBracket = storyTemplate.indexOf("]", startBracket);
            
            if (endBracket == -1) {
                System.out.println("Error: Incomplete placeholder found. Story will be printed as is from this point.");
                break;
            }
            
            String placeholderKey = storyTemplate.substring(startBracket + 1, endBracket);

            String prompt = placeholderKey.substring(0, 1).toUpperCase() + placeholderKey.substring(1);
            
            System.out.print("Enter a " + prompt + ": ");
            
            String userInput = scanner.nextLine();
            
            storyTemplate = storyTemplate.substring(0, startBracket) +
                            userInput +
                            storyTemplate.substring(endBracket + 1);
        }

        scanner.close();

        System.out.println("\n--- Your Completed Story ---\n");
        System.out.println(storyTemplate);
    }
}
