
public class LoopPuzzles {

    // Read REQ 02
    public int stepsToOne(int start) {
        if (start <= 0) {
            return -1;
        }

        int steps = 0;

        while (start != 1) {
            if (start % 2 == 0) {
                start = start / 2;
            } else {
                start = 3 * start + 1;
            }
            steps++;
        }

        return steps;
    }

    // Read REQ 03
    public int sumDigits(int n) {
        n = Math.abs(n);
        int sum = 0;

        while (n > 0) {
            sum += n % 10;
            n = n / 10;
        }

        return sum;
    }

    // Read REQ 04
    public int reverseDigits(int n) {
        boolean negative = n < 0;
        n = Math.abs(n);
        int reversed = 0;

        while (n > 0) {
            reversed = reversed * 10 + n % 10;
            n = n / 10;
        }

        if (negative) {
            return -reversed;
        }

        return reversed;
    }

    // Read REQ 05
    public boolean isPowerOfThree(int n) {
        if (n <= 0) {
            return false;
        }

        while (n % 3 == 0) {
            n = n / 3;
        }

        return n == 1;
    }

    // Read REQ 06
    public int firstRunningTotalAbove(int limit) {
        int total = 0;
        int next = 1;

        while (total <= limit) {
            total += next;
            next++;
        }

        return total;
    }

    // Read REQ 07
    public String readUntilSentinel(String csv, String sentinel) {
        String unread = csv;
        String result = "";

        while (!unread.equals("")) {
            int commaIndex = unread.indexOf(",");
            String token;

            if (commaIndex == -1) {
                token = unread;
                unread = "";
            } else {
                token = unread.substring(0, commaIndex);
                unread = unread.substring(commaIndex + 1);
            }

            if (token.equals(sentinel)) {
                return result;
            }

            if (!result.equals("")) {
                result += " ";
            }

            result += token;
        }

        return result;
    }
}
