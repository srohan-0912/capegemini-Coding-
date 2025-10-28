public class findRepAndMissingNum {
    public static void main(String[] args) {
     int nums[] = {3, 5, 4, 1, 1};
        int result[] = findErrorNums(nums);
        System.out.println("Repeating: " + result[0] + ", Missing: " + result[1]);
    }

    public static int[] findErrorNums(int[] nums) {
        int mis = 0;
        int rep = 0;
        int[] val = new int[nums.length + 1];

        for (int n : nums) {
            val[n]++;
        }

        for (int i = 1; i <= nums.length; i++) {
            if (val[i] == 0) {
                mis = i;
            } else if (val[i] >= 2) {
                rep = i;
            }
        }

        return new int[]{rep, mis};
    }
}