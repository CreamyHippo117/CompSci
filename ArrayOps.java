public class ArrayOps {

    // Read REQ 02
    public String toText(int[] nums) {
        String text = "[";
        for (int i = 0; i < nums.length; i++) {
            if (i > 0){
                text += ", ";
            }
            text += nums[i];
        }
        text += "]";

        return text;
    }

    // Read REQ 03
    public int[] numbersFrom(int start, int end) {
          if (end <= start) {
            return new int[0];
        }

        int[] array = new int[end - start];

        for (int i = start; i < end; i++) {
            array[i - start] = i;
        }

        return array;
    }

    // Read REQ 04
    public double averageLength(String[] words) {
        if (words.length == 0){
            return 0.0;
        }
        int total = 0;
        for (int i = 0; i < words.length; i++) {
            total += words[i].length();
        }
        double trueTotal = total/words.length;
        return trueTotal;
    }

    // Read REQ 05
    public boolean hasWord(String[] words, String target) {
        for (int i = 0; i < words.length; i++) {
            if (words[i].equals(target)){
                return true;
            }
        }
        return false;
    }

    // Read REQ 06
    public int indexOfLongest(String[] words) {
        if (words.length == 0){
            return -1;
        }
        int HighestCurrent = 0;
        for (int i = 0; i < words.length; i++) {
            if (HighestCurrent >= words[i].length()) {
                HighestCurrent = words[i].length();
            }
            }
            return HighestCurrent;
        }
    

    // Read REQ 07
    public boolean isIncreasing(int[] nums) {
        int current = 0;
        for (int i = 0; i < nums.length; i++) {
            if (current < nums[i]){
                return false;
            }
        }
        return true;
    }

    // Read REQ 08
    public int[] reversed(int[] nums) {
        int [] array = new int[nums.length];
        int index = 0;
        for (int i = nums.length - 1; i >= 0; i--) {
            array[index] = nums[i];
            index++;
        }
        return array;
    }

    // Read REQ 09
    public int[] removeAndShift(int[] nums, int index) {
      for (int i = index; i < nums.length - 1; i++) {
        nums[i] = nums[i+1];
      }
       nums[nums.length-1] = 0;
       return nums;
    }

    // Read REQ 10
    public int[] valuesInRange(int[] nums, int low, int high) {
    int count = 0;
       for (int i = 0; i < nums.length; i++) {
         if (nums[i] >= low && nums[i] <= high) {
            count++;
         }
       }
       int [] array = new int[count];
       int index = 0;
       for (int i = 0; i < array.length; i++) {
        if (nums[i] >= low && nums[i] <= high) {
            array[index] = nums[i];
            index++;
        }
       }
       return array;
    }

        public boolean hasMatchingEnds(int[] nums, int n) {
        for (int i = 0; i < n; i++) {
            if (nums[i] != nums[nums.length - n + i]) {
                return false;
            }
        }

        return true;
    }

      public int sumSkipping13(int[] nums) {
        int sum = 0;

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != 13 && (i == 0 || nums[i - 1] != 13)) {
                sum += nums[i];
            }
        }

        return sum;
      }
    }