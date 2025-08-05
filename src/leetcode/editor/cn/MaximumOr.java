//给你一个下标从 0 开始长度为 n 的整数数组 nums 和一个整数 k 。每一次操作中，你可以选择一个数并将它乘 2 。 
//
// 你最多可以进行 k 次操作，请你返回 nums[0] | nums[1] | ... | nums[n - 1] 的最大值。 
//
// a | b 表示两个整数 a 和 b 的 按位或 运算。 
//
// 
//
// 示例 1： 
//
// 
//输入：nums = [12,9], k = 1
//输出：30
//解释：如果我们对下标为 1 的元素进行操作，新的数组为 [12,18] 。此时得到最优答案为 12 和 18 的按位或运算的结果，也就是 30 。
// 
//
// 示例 2： 
//
// 
//输入：nums = [8,1,2], k = 2
//输出：35
//解释：如果我们对下标 0 处的元素进行操作，得到新数组 [32,1,2] 。此时得到最优答案为 32|1|2 = 35 。
// 
//
// 
//
// 提示： 
//
// 
// 1 <= nums.length <= 10⁵ 
// 1 <= nums[i] <= 10⁹ 
// 1 <= k <= 15 
// 
//
// Related Topics 贪心 位运算 数组 前缀和 
// 👍 75 👎 0

// 1000
// 0001
// 0010
// 100011

// 1100  11000  01100
// 1001  01001  10010
// 1101  11001  11110

// 1100
// 1001
// 1101
// 0100
package leetcode.editor.cn;

public class MaximumOr {

    public static void main(String[] args) {
        Solution solution = new MaximumOr().new Solution();
        System.out.println(solution.maximumOr(new int[]{12, 9}, 1));
        System.out.println(solution.maximumOr(new int[]{8, 1, 2}, 2));
    }

    //leetcode submit region begin(Prohibit modification and deletion)
    class Solution {
        public long maximumOr(int[] nums, int k) {
            int n = nums.length;
            // 前缀数组
            int[] prefix = new int[n + 1];

            for (int i = 0; i < n; i++) {
                prefix[i + 1] = prefix[i] | nums[i];
            }

            // 后缀数组
            int[] suffix = new int[n + 1];
            for (int i = n - 1; i >= 0; i--) {
                // [1,2,3,4]
                // suffix[4] = 0
                // suffix[3] = suffix[4] | nums[3] = 0 | nums[3]
                // suffix[2] = suffix[3] | nums[2] = 0 | nums[3] | nums[2]
                // suffix[1] = suffix[2] | nums[1] = 0 | nums[3] | nums[2] | nums[1]
                // suffix[0] = suffix[1] | nums[0] = 0 | nums[3] | nums[2] | nums[1] | nums[0]
                suffix[i] = suffix[i + 1] | nums[i];
            }

            // 对数组中的每个元素都执行k次左移操作,将新生成的数与数组中其他元素进行或操作,更新最大的异或结果值maxOr
            long maxOr = 0;
            for (int i = 0; i < n; i++) {
                long newValue = (long) nums[i] << k;
                // i=1 时,prefix[1] | newValue | suffix[2] =  0 | nums[1] | newValue | 0 | nums[2] | nums[3]
                maxOr = Math.max(maxOr, prefix[i] | newValue | suffix[i + 1]);
            }
            return maxOr;
        }


    }
//leetcode submit region end(Prohibit modification and deletion)

}
