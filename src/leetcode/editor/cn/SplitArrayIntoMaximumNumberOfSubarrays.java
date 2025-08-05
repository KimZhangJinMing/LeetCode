//给你一个只包含 非负 整数的数组 nums 。 
//
// 我们定义满足 l <= r 的子数组 nums[l..r] 的分数为 nums[l] AND nums[l + 1] AND ... AND nums[
//r] ，其中 AND 是按位与运算。 
//
// 请你将数组分割成一个或者更多子数组，满足： 
//
// 
// 每个 元素都 只 属于一个子数组。 
// 子数组分数之和尽可能 小 。 
// 
//
// 请你在满足以上要求的条件下，返回 最多 可以得到多少个子数组。 
//
// 一个 子数组 是一个数组中一段连续的元素。 
//
// 
//
// 示例 1： 
//
// 
//输入：nums = [1,0,2,0,1,2]
//输出：3
//解释：我们可以将数组分割成以下子数组：
//- [1,0] 。子数组分数为 1 AND 0 = 0 。
//- [2,0] 。子数组分数为 2 AND 0 = 0 。
//- [1,2] 。子数组分数为 1 AND 2 = 0 。
//分数之和为 0 + 0 + 0 = 0 ，是我们可以得到的最小分数之和。
//在分数之和为 0 的前提下，最多可以将数组分割成 3 个子数组。所以返回 3 。
// 
//
// 示例 2： 
//
// 
//输入：nums = [5,7,1,3]
//输出：1
//解释：我们可以将数组分割成一个子数组：[5,7,1,3] ，分数为 1 ，这是可以得到的最小总分数。
//在总分数为 1 的前提下，最多可以将数组分割成 1 个子数组。所以返回 1 。
// 
//
// 
//
// 提示： 
//
// 
// 1 <= nums.length <= 10⁵ 
// 0 <= nums[i] <= 10⁶ 
// 
//
// Related Topics 贪心 位运算 数组 
// 👍 16 👎 0


package leetcode.editor.cn;

public class SplitArrayIntoMaximumNumberOfSubarrays {

    public static void main(String[] args) {
        Solution solution = new SplitArrayIntoMaximumNumberOfSubarrays().new Solution();
        System.out.println(solution.maxSubarrays(new int[]{1, 0, 2, 0, 1, 2}));
        System.out.println(solution.maxSubarrays(new int[]{5, 7, 1, 3}));
        System.out.println(solution.maxSubarrays(new int[]{1, 2, 2, 1}));
    }

    //leetcode submit region begin(Prohibit modification and deletion)
    class Solution {
        // public int maxSubarrays(int[] nums) {
        //     if (nums == null || nums.length == 0) {
        //         return 0;
        //     }
        //     // 计算出数组中全部元素与运算的结果
        //     // 与运算的初始值不能为0,应该是全为1的数值
        //     int min = Integer.MAX_VALUE;
        //     for (int num : nums) {
        //         min &= num;
        //     }
        //     // 如果与运算的结果不为0,则全部元素组成一个子数组时,总分数最小
        //     if (min != 0) {
        //         return 1;
        //     }
        //     // 如果与运算的结果为0,则遍历数组,只要连续的几个元素的与运算结果为0,则可以组成一个子数组
        //     int count = 0;
        //     int result = Integer.MAX_VALUE;
        //     for (int num : nums) {
        //         result &= num;
        //         if (result == min) {
        //             count++;
        //             result = Integer.MAX_VALUE;
        //         }
        //     }
        //     return count;
        // }


        // public int maxSubarrays(int[] nums) {
        //     int min = Integer.MAX_VALUE;// 记录数组中全部元素与运算的结果
        //     int current = Integer.MAX_VALUE; // 记录当前遍历过的元素与运算的结果
        //     int count = 0;// 统计子数组的数量
        //     for (int num : nums) {
        //         current &= num;
        //         min &= num;
        //         // 如果当前与运算的结果为0,说明可以将当前元素组成一个子数组
        //         if (current == 0) {
        //             count++;
        //             // 重置current,进行下一次计算
        //             current = Integer.MAX_VALUE;
        //         }
        //     }
        //     return min != 0 ? 1 : count;
        // }


        public int maxSubarrays(int[] nums) {
            int result = -1; // 记录当前遍历过的元素与运算的结果
            int count = 0;
            for (int num : nums) {
                result &= num;
                // 如果当前与运算的结果为0,说明可以将当前元素组成一个子数组
                if (result == 0) {
                    count++;
                    result = -1;
                }
            }
            return Math.max(count, 1);
        }
    }
//leetcode submit region end(Prohibit modification and deletion)

}
