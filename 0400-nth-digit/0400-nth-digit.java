class Solution {
    public int findNthDigit(int n) {
        long digitLength = 1;
        long rangeCount = 9;
        long start = 1;

        while (n > digitLength * rangeCount) {
            n -= digitLength * rangeCount;
            digitLength++;
            rangeCount *= 10;
            start *= 10;
        }

        long targetNum = start + (n - 1) / digitLength;

        int digitIndex = (int) ((n - 1) % digitLength);
        char result = Long.toString(targetNum).charAt(digitIndex);

        return result - '0';
    }
}