package twoSum;

public class test {
    public static void main(String[] args) {
        Solution solution = new Solution();

        int[] nums = {2, 7, 11, 15};
        int target = 9;

        int[] result = solution.twoSum(nums, target);

        System.out.println("Entrada: nums = [2,7,11,15], target = 9");
        System.out.println("Saída: [" + result[0] + "," + result[1] + "]");
    }
}