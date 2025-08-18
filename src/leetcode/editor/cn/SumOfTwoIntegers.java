//给你两个整数 a 和 b ，不使用 运算符 + 和 - ，计算并返回两整数之和。 
//
// 
//
// 示例 1： 
//
// 
//输入：a = 1, b = 2
//输出：3
// 
//
// 示例 2： 
//
// 
//输入：a = 2, b = 3
//输出：5
// 
//
// 
//
// 提示： 
//
// 
// -1000 <= a, b <= 1000 
// 
//
// Related Topics 位运算 数学 
// 👍 766 👎 0

// 0010 0001
// 0011 0010
// 0001 0011

// 0: 0+0 1+1
// 1: 0+1 1+0
package leetcode.editor.cn;

public class SumOfTwoIntegers {

    public static void main(String[] args) {
        Solution solution = new SumOfTwoIntegers().new Solution();
        System.out.println(solution.getSum(1, 2));
        System.out.println(solution.getSum(2, 3));
        System.out.println(solution.getSum(20, 30));
    }

    //leetcode submit region begin(Prohibit modification and deletion)
    class Solution {
        public int getSum(int a, int b) {
            while (b != 0) { // b 存储「进位值」，进位为 0 时结束
                int carry = (a & b) << 1; // 计算进位
                a = a ^ b; // 计算「无进位和」，覆盖到 a
                b = carry; // 进位值赋给 b，进入下一轮
            }
            return a;
        }
    }
//leetcode submit region end(Prohibit modification and deletion)

}
