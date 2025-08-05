//给你一个长度为 n 的整数数组 nums 。 
//
// 考虑 nums 中进行 按位与（bitwise AND）运算得到的值 最大 的 非空 子数组。 
//
// 
// 换句话说，令 k 是 nums 任意 子数组执行按位与运算所能得到的最大值。那么，只需要考虑那些执行一次按位与运算后等于 k 的子数组。 
// 
//
// 返回满足要求的 最长 子数组的长度。 
//
// 数组的按位与就是对数组中的所有数字进行按位与运算。 
//
// 子数组 是数组中的一个连续元素序列。 
//
// 
//
// 示例 1： 
//
// 
//输入：nums = [1,2,3,3,2,2]
//输出：2
//解释：
//子数组按位与运算的最大值是 3 。
//能得到此结果的最长子数组是 [3,3]，所以返回 2 。
// 
//
// 示例 2： 
//
// 
//输入：nums = [1,2,3,4]
//输出：1
//解释：
//子数组按位与运算的最大值是 4 。 
//能得到此结果的最长子数组是 [4]，所以返回 1 。
// 
//
// 
//
// 提示： 
//
// 
// 1 <= nums.length <= 10⁵ 
// 1 <= nums[i] <= 10⁶ 
// 
//
// Related Topics 位运算 脑筋急转弯 数组 
// 👍 30 👎 0


package leetcode.editor.cn;

public class LongestSubarrayWithMaximumBitwiseAnd {

    public static void main(String[] args) {
        Solution solution = new LongestSubarrayWithMaximumBitwiseAnd().new Solution();
        System.out.println(solution.longestSubarray(new int[]{1, 2, 3, 3, 2, 2}));
        System.out.println(solution.longestSubarray(new int[]{1, 2, 3, 4}));
        System.out.println(solution.longestSubarray(new int[]{311155, 311155, 311155, 311155, 311155, 311155, 311155, 311155, 201191, 311155}));
    }

    //leetcode submit region begin(Prohibit modification and deletion)
    class Solution {
        public int longestSubarray(int[] nums) {
            int max = 0;
            int currentCount = 0;// 记录当前正在处理的连续序列的长度。当序列被打断时重置为0
            int maxCount = 0; // 记录历史上出现过的最长连续序列的长度。每次 currentCount 更新时，检查是否需要更新 maxCount
            for (int num : nums) {
                if (num > max) {
                    max = num;
                    // 遇到更大的值,重置最大值和计数为1
                    // 只要数组中有元素,maxCount和currentCount的初始值就为1
                    maxCount = 1;
                    currentCount = 1;
                } else if (num == max) {
                    currentCount++;
                    // 更新历史maxCount
                    if (currentCount > maxCount) {
                        maxCount = currentCount;
                    }
                } else {
                    // 重置当前最大值的计数
                    currentCount = 0;
                }
            }
            return maxCount;
        }
    }
//leetcode submit region end(Prohibit modification and deletion)

}
