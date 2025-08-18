//给你两个整数 left 和 right ，表示区间 [left, right] ，返回此区间内所有数字 按位与 的结果（包含 left 、right 端点）
//。 
//
// 
//
// 示例 1： 
//
// 
//输入：left = 5, right = 7
//输出：4
// 
//
// 示例 2： 
//
// 
//输入：left = 0, right = 0
//输出：0
// 
//
// 示例 3： 
//
// 
//输入：left = 1, right = 2147483647
//输出：0
// 
//
// 
//
// 提示： 
//
// 
// 0 <= left <= right <= 2³¹ - 1 
// 
//
// Related Topics 位运算 
// 👍 559 👎 0

// 0101
// 0110
// 0111
// 0100

package leetcode.editor.cn;

public class BitwiseAndOfNumbersRange {

    public static void main(String[] args) {
        Solution solution = new BitwiseAndOfNumbersRange().new Solution();
        System.out.println(solution.rangeBitwiseAnd(5, 7));
        System.out.println(solution.rangeBitwiseAnd(0, 0));
        System.out.println(solution.rangeBitwiseAnd(1, 2147483647));
        System.out.println(solution.rangeBitwiseAnd(2147483646, 2147483647));
    }

    //leetcode submit region begin(Prohibit modification and deletion)
    class Solution {

        public int rangeBitwiseAnd(int left, int right) {
                // 记录left或right右移的次数
                int cnt = 0;
                // 寻找left和right的公共前缀,当left=right时,left和right的公共前缀一致
                while (left != right) {
                    left >>= 1;
                    right >>= 1;
                    cnt++;
                }
                // left和right的公共前缀左移cnt位,公共前缀后的位补0
                return left << cnt;
        }


        // public int rangeBitwiseAnd(int left, int right) {
        //     int len = Integer.SIZE - Integer.numberOfLeadingZeros(left ^ right);
        //     int mask = (1 << len) - 1;
        //     return left & (~mask);
        // }


        // public int rangeBitwiseAnd(int left, int right) {
        //     while (right > left) {
        //         right = right & (right - 1);
        //     }
        //     return right;
        // }

        /**
         * 不通过, 时间复杂度太高, 8265 / 8272
         * @param left
         * @param right
         * @return
         */
        // public int rangeBitwiseAnd(int left, int right) {
        //     int ans = 0;
        //     for (int i = 0; i < 32; i++) {
        //         boolean allOne = true;
        //         for (int j = left; j >= 0 && j <= right; j++) {
        //             if ((j >> i & 1) == 0) {
        //                 allOne = false;
        //                 break;
        //             }
        //         }
        //         if (allOne) {
        //             ans |= 1 << i;
        //         }
        //     }
        //     return ans;
        // }
    }
//leetcode submit region end(Prohibit modification and deletion)

}
