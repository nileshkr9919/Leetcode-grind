class Solution {
    public int secondHighest(String s) {
        int largest = -1, secondLargest = -1;

        for (char ch : s.toCharArray()) {
            if (Character.isDigit(ch)) {
                int val = ch - '0';

                if (val > largest) {
                    secondLargest = largest;
                    largest = val;
                } else if (val < largest && val > secondLargest) {
                    secondLargest = val;
                }
            }
        }

        return secondLargest;
    }
}