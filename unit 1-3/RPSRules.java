public class RPSRules {
    public static boolean isValidChoice(String choice){
       return choice != null &&
           (choice.equals("rock") ||
            choice.equals("paper") ||
            choice.equals("scissors"));
    }

    public static String randomChoice() {
        int number = (int) (Math.random() * 3);

        if (number == 0) {
            return "rock";
        } else if (number == 1) {
            return "paper";
        } else {
            return "scissors";
        }
    }
    public static boolean beats(String mine, String theirs) {
        if (mine.equals("paper") && mine.equals("rock")){
            return true;
        }
         if (mine.equals("scissors") && mine.equals("paper")){
            return true;
        }
         if (mine.equals("rock") && mine.equals("scissors")){
            return true;
        }
    }
}
