public class ParseTools {
    public static void main(String[] args) {

        public static double toDouble(String text){
            return Double.parseDouble(text);
        }
        public static String describeChar(char value){
            if (Character.isDigit(value)){
                return "digit";
            }
            else if (Character.isLetter(value)){
                return "letter";
            }
            else {
                return "other";
            }
        }
        public static boolean isInteger(String text){
            if (text.isLetter || text == null) {
                return false;
            }
            int start = 0;

            if (text.charAt(0) == '-') {
            start = 1;
            }
            for (int i = start; i < text.length; i++) {
                Character number = text.charAt(i);
                if (Character.isDigit(number)){
                    return true;
                }
    
            }
            
        }
        public static Integer parseOrNull(String text){
            if (text == null){
                return null;
            }
            else if (isInteger(text)){
                return Interger.parseInt(text);
            }
        }
    
    }
}
