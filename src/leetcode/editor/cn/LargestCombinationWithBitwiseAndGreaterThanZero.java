//对数组 nums 执行 按位与 相当于对数组 nums 中的所有整数执行 按位与 。 
//
// 
// 例如，对 nums = [1, 5, 3] 来说，按位与等于 1 & 5 & 3 = 1 。 
// 同样，对 nums = [7] 而言，按位与等于 7 。 
// 
//
// 给你一个正整数数组 candidates 。计算 candidates 中的数字每种组合下 按位与 的结果。 
//
// 返回按位与结果大于 0 的 最长 组合的长度。 
//
// 
//
// 示例 1： 
//
// 
//输入：candidates = [16,17,71,62,12,24,14]
//输出：4
//解释：组合 [16,17,62,24] 的按位与结果是 16 & 17 & 62 & 24 = 16 > 0 。
//组合长度是 4 。
//可以证明不存在按位与结果大于 0 且长度大于 4 的组合。
//注意，符合长度最大的组合可能不止一种。
//例如，组合 [62,12,24,14] 的按位与结果是 62 & 12 & 24 & 14 = 8 > 0 。
// 
//
// 示例 2： 
//
// 
//输入：candidates = [8,8]
//输出：2
//解释：最长组合是 [8,8] ，按位与结果 8 & 8 = 8 > 0 。
//组合长度是 2 ，所以返回 2 。
// 
//
// 
//
// 提示： 
//
// 
// 1 <= candidates.length <= 10⁵ 
// 1 <= candidates[i] <= 10⁷ 
// 
//
// Related Topics 位运算 数组 哈希表 计数 
// 👍 84 👎 0


package leetcode.editor.cn;

import java.util.Arrays;

public class LargestCombinationWithBitwiseAndGreaterThanZero {

    public static void main(String[] args) {
        Solution solution = new LargestCombinationWithBitwiseAndGreaterThanZero().new Solution();
        System.out.println(solution.largestCombination(new int[]{16, 17, 71, 62, 12, 24, 14}));
        System.out.println(solution.largestCombination(new int[]{8, 8}));
    }

    //leetcode submit region begin(Prohibit modification and deletion)
    class Solution {

        public int largestCombination(int[] candidates) {
            int[] counts = new int[24];
            for (int candidate : candidates) {
                int i = 0;
                while (candidate != 0) {
                    counts[i] += candidate & 1;
                    i++;
                    candidate >>= 1;
                }
            }
            return Arrays.stream(counts).max().getAsInt();
        }

        // public int largestCombination(int[] candidates) {
        //     int count = 0;
        //     int ans = 0;
        //     for (int i = 0; i < 25; i++) {
        //         for (int candidate : candidates) {
        //             count += (candidate >> i) & 1;
        //         }
        //         ans = Math.max(ans, count);
        //         count = 0;
        //     }
        //     return ans;
        // }
    }
//leetcode submit region end(Prohibit modification and deletion)

}
