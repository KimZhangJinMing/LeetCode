//给你两个整数 n 和 x 。你需要构造一个长度为 n 的 正整数 数组 nums ，对于所有 0 <= i < n - 1 ，满足 nums[i + 1] 
//大于 nums[i] ，并且数组 nums 中所有元素的按位 AND 运算结果为 x 。 
//
// 返回 nums[n - 1] 可能的 最小 值。 
//
// 
//
// 示例 1： 
//
// 
// 输入：n = 3, x = 4 
// 
//
// 输出：6 
//
// 解释： 
//
// 数组 nums 可以是 [4,5,6] ，最后一个元素为 6 。 
//
// 示例 2： 
//
// 
// 输入：n = 2, x = 7 
// 
//
// 输出：15 
//
// 解释： 
//
// 数组 nums 可以是 [7,15] ，最后一个元素为 15 。 
//
// 
//
// 提示： 
//
// 
// 1 <= n, x <= 10⁸ 
// 
//
// Related Topics 位运算 
// 👍 64 👎 0

// 0100
// 0111
// 0100
package leetcode.editor.cn;

public class MinimumArrayEnd {

    public static void main(String[] args) {
        Solution solution = new MinimumArrayEnd().new Solution();
        System.out.println(solution.minEnd(3, 4));
        System.out.println(solution.minEnd(2, 7));
        // System.out.println(solution.minEnd(4, 1));
    }

    //leetcode submit region begin(Prohibit modification and deletion)
    class Solution {
        // public long minEnd(int n, int x) {
        //     int[] ans = new int[n];
        //     ans[0] = x;
        //     for (int i = 1; i < n; i++) {
        //         int next = ans[i - 1] + 1;
        //         while ((next & x) != x) {
        //             next++;
        //         }
        //         ans[i] = next;
        //     }
        //     return ans[n - 1];
        // }

        // public long minEnd(int n, int x) {
        //     long ans = x;
        //     // 长度为n的数组,自然数序列的元素为n-1
        //     int target = n - 1;
        //     int i = 0; // 控制自然序列元素的循环
        //     int j = 0; // 控制x的循环
        //     // 遍历自然数序列的每一位
        //     while ((target >> i) > 0) {
        //         // 判断ans在第j位上为0
        //         if (((ans >> j) & 1) == 0) {
        //             // 把自然序列中的1的位移动到x的相应位置
        //             // target的最后一位左移j位,通过或运算合并到ans的第j位上
        //             ans |= (long) (target >> i & 1) << j;
        //             i++;
        //         }
        //         j++;
        //     }
        //     return ans;
        // }

        public long minEnd(int n, int x) {
            long ans = x;
            // 先将x取反,原本二进制的0变成二进制的1
            long tmp = ~x;
            int target = n - 1;
            int i = 0;
            while ((target >> i) > 0) {
                // 取出最后一位1的位置
                long lowBit = tmp & -tmp;
                // 将自然序列的1移动到x的1的相应位置
                ans |= ((target >> i) & 1) * lowBit;
                i++;
                // tmp中的最后一个1已经被置换,需要去掉
                tmp ^= lowBit; // 或者tmp &= (tmp - 1);
            }
            return ans;
        }
    }
//leetcode submit region end(Prohibit modification and deletion)

}
