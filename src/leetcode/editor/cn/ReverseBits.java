//颠倒给定的 32 位无符号整数的二进制位。 
//
// 提示： 
//
// 
// 请注意，在某些语言（如 Java）中，没有无符号整数类型。在这种情况下，输入和输出都将被指定为有符号整数类型，并且不应影响您的实现，因为无论整数是有符号的
//还是无符号的，其内部的二进制表示形式都是相同的。 
// 在 Java 中，编译器使用二进制补码记法来表示有符号整数。 
// 
//
// 
//
// 示例 1： 
//
// 
// 输入：n = 43261596 
// 
//
// 输出：964176192 
//
// 解释： 
//
// 
// 
// 
// 整数 
// 二进制 
// 
// 
// 43261596 
// 00000010100101000001111010011100 
// 
// 
// 964176192 
// 00111001011110000010100101000000 
// 
// 
// 
//
// 示例 2： 
//
// 
// 输入：n = 2147483644 
// 
//
// 输出：1073741822 
//
// 解释： 
//
// 
// 
// 
// 整数 
// 二进制 
// 
// 
// 2147483644 
// 01111111111111111111111111111100 
// 
// 
// 1073741822 
// 00111111111111111111111111111110 
// 
// 
// 
//
// 
//
// 提示： 
//
// 
// 0 <= n <= 2³¹ - 2 
// n 为偶数 
// 
//
// 
//
// 进阶: 如果多次调用这个函数，你将如何优化你的算法？ 
//
// Related Topics 位运算 分治 
// 👍 743 👎 0

// 0001
// 0010
// 0100
// 1000

package leetcode.editor.cn;

public class ReverseBits {

    public static void main(String[] args) {
        Solution solution = new ReverseBits().new Solution();
        System.out.println(solution.reverseBits(43261596));
        System.out.println(solution.reverseBits(2147483644));
    }

    //leetcode submit region begin(Prohibit modification and deletion)
    class Solution {

        public int reverseBits(int n) {
            n = ((n & 0xaaaaaaaa) >>> 1) | ((n & 0x55555555) << 1);
            n = ((n & 0xcccccccc) >>> 2) | ((n & 0x33333333) << 2);
            n = ((n & 0xf0f0f0f0) >>> 4) | ((n & 0x0f0f0f0f) << 4);
            n = ((n & 0xff00ff00) >>> 8) | ((n & 0x00ff00ff) << 8);
            return (n >>> 16) | (n << 16);
        }

        // public int reverseBits(int n) {
        //     int ans = 0;
        //     for (int i = 0; i < 32 && n != 0; i++) {
        //         ans |= (n & 1) << (31 - i);
        //         n >>= 1;
        //     }
        //     return ans;
        // }

        // public int reverseBits(int n) {
        //     int ans = 0;
        //     // 从高位遍历到低位
        //     for (int i = 31; i >= 0; i--) {
        //         int bit = (n >> i) & 1;
        //         // 左移(31-i)位实现对称
        //         ans |= bit << (31 - i);
        //     }
        //     return ans;
        // }

        // public int reverseBits(int n) {
        //     int ans = 0;
        //     for (int i = 0; i <= 31; i++) {
        //         int bit = (n >> i) & 1;
        //         ans |= bit << (31 - i);
        //     }
        //     return ans;
        // }

        /**
         * 利用字符串存储
         * 时间复杂度: O(n), n为二进制数位数
         * 空间复杂度: O(1)
         */
        // public int reverseBits(int n) {
        //     StringBuffer sb = new StringBuffer();
        //     for (int i = 0; i < 32; i++) {
        //         int bit = (n >> i) & 1;
        //         sb.append(bit);
        //     }
        //     return Integer.parseInt(sb.toString(), 2);
        // }

        /**
         * 利用栈存储
         * 时间复杂度: O(n), n为二进制数位数
         * 空间复杂度: O(n)
         */
        // public int reverseBits(int n) {
        //     Stack<String> stack = new Stack<>();
        //     for (int i = 31; i >= 0; i--) {
        //         int bit = (n >> i) & 1;
        //         stack.add(bit + "");
        //     }
        //     StringBuilder ans = new StringBuilder();
        //     while (!stack.empty()) {
        //         ans.append(stack.pop());
        //     }
        //     return Integer.parseInt(ans.toString(), 2);
        // }
    }
//leetcode submit region end(Prohibit modification and deletion)

}
