//你有一个数组 nums ，它只包含 正 整数，所有正整数的数位长度都 相同 。 
//
// 两个整数的 数位差 指的是两个整数 相同 位置上不同数字的数目。 
//
// 请你返回 nums 中 所有 整数对里，数位差之和。 
//
// 
//
// 示例 1： 
//
// 
// 输入：nums = [13,23,12] 
// 
//
// 输出：4 
//
// 解释： 计算过程如下： - 13 和 23 的数位差为 1 。 - 13 和 12 的数位差为 1 。 - 23 和 12 的数位差为 2 。 所以所有整
//数数对的数位差之和为 1 + 1 + 2 = 4 。 
//
// 示例 2： 
//
// 
// 输入：nums = [10,10,10,10] 
// 
//
// 输出：0 
//
// 解释： 数组中所有整数都相同，所以所有整数数对的数位不同之和为 0 。 
//
// 
//
// 提示： 
//
// 
// 2 <= nums.length <= 10⁵ 
// 1 <= nums[i] < 10⁹ 
// nums 中的整数都有相同的数位长度。 
// 
//
// Related Topics 数组 哈希表 数学 计数 
// 👍 53 👎 0


package leetcode.editor.cn;

public class SumOfDigitDifferencesOfAllPairs {

    public static void main(String[] args) {
        Solution solution = new SumOfDigitDifferencesOfAllPairs().new Solution();
        System.out.println(solution.sumDigitDifferences(new int[]{13, 23, 12}));
        System.out.println(solution.sumDigitDifferences(new int[]{10, 10, 10, 10}));
    }

    //leetcode submit region begin(Prohibit modification and deletion)
    class Solution {

        // public long sumDigitDifferences(int[] nums) {
        //     int n = nums.length;
        //     int numLength = String.valueOf(nums[0]).length();
        //     int[][] cnts = new int[numLength][10];
        //     long ans = 0;
        //     // 遍历数组的每个元素
        //     for (int i = 0; i < n; i++) {
        //         // 遍历每个元素的所有位
        //         for (int j = 0; j < numLength; j++) {
        //             ans += i - cnts[j][nums[i] % 10]++;
        //             nums[i] /= 10;
        //         }
        //     }
        //     return ans;
        // }

        public long sumDigitDifferences(int[] nums) {
            long ans = 0;
            int n = nums.length;
            // 每次循环nums[i]都会除以10,如果nums[0]<0,说明该数字的所有长度都已经处理
            while (nums[0] > 0) {
                int[] cnts = new int[10];
                for (int i = 0; i < n; i++) {
                    cnts[nums[i] % 10]++;
                    nums[i] /= 10; // 这里需要将数字除以10后重新赋值给nums[i],所以用增强的for循环不合适
                }
                // 统计某一个位上的数位差
                for (int cnt : cnts) {
                    ans += (long) cnt * (nums.length - cnt);
                }
            }
            return ans / 2;
        }
    }
//leetcode submit region end(Prohibit modification and deletion)

}
