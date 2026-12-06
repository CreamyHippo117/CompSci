public class Phrase {

    private String text;

    public Phrase(String newText){
        text = newText;
    }

    public String getText(){
        return text;
    }

    // Read REQ 03
    public String reversed() {
        String s = "";
        for (int counter = text.length() - 1; counter >= 0; counter -= 1){
            s += text.charAt(counter);
        }
        return s;
    }

    // Read REQ 04
    public int countChar(char target) {
        int count = 0;

        for (int i = 0; i < text.length(); i++){
            if (text.charAt(i) == target){
                count ++;
            }
        }
        return count;
    }

    // Read REQ 05
    public boolean isAllDigits() {
        if (text.length() == 0){
            return false;
        }
        {
            for (int i = 0; i < text.length() - 1; i ++){
               char c = text.charAt(i);

               if (c < '0' || c > '9'){
                return false;
               }
            
            }
            
        }
        return true;
    }

    // Read REQ 06
    public int countAdjacentPairs() {
        int total = 0;
        for (int count = 0; count < text.length() - 1; count ++){
            if (text.charAt(count) == text.charAt(count + 1)){
                total ++;
            }
        }
     return total;
    }

    // Read REQ 07
    public int countOccurrences(String target) {
        int total = 0;
        for (int count = 0; count <= text.length() - target.length(); count ++){
            if (text.substring(count, count + target.length()).equals(target)){
                total ++;
            }
        }
        return total;
    }

    // Read REQ 08
    public String capitalizeWords() {
        String result = "";

        for (int count = 0; count < text.length(); count++){
            String current = text.substring(count, count + 1);
        if (count == 0 || text.charAt(count - 1) == ' '){
            result += current.toUpperCase();
        }
        else {
            result += current;
        }
        }
        return result;
    }

    // Read REQ 09
    public boolean isPalindrome() {
         for (int i = 0; i < text.length() / 2; i++) {
            String left = text.substring(i, i + 1).toLowerCase();
            String right = text.substring(
                text.length() - 1 - i,
                text.length() - i
            ).toLowerCase();

            if (!left.equals(right)) {
                return false;
            }
        }

        return true;
    }

    
    public String everyNthChar(int n) {
        String result = "";

        for (int i = 0; i < text.length(); i += n) {
            result += text.charAt(i);
        }

        return result;
    }

    public boolean isPalindromeIgnoringSpaces() {
        int left = 0;
        int right = text.length() - 1;

        while (left < right) {
            if (text.charAt(left) == ' ') {
                left++;
            } else if (text.charAt(right) == ' ') {
                right--;
            } else {
                String a = text.substring(left, left + 1).toLowerCase();
                String b = text.substring(right, right + 1).toLowerCase();

                if (!a.equals(b)) {
                    return false;
                }

                left++;
                right--;
            }
        }

        return true;
    }
}

