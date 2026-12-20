class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int[] result = new int[temperatures.length];
        for (int i = 0; i < temperatures.length; i++) {
            int count = 0;
            int j = i;
            while (temperatures[i] >= temperatures[j]) {
                j++;
                count++;
                if (j == temperatures.length) {
                    count = 0;
                    break;
                }
            }
            result[i] = count;
        }
        return result;
    }
}
