//列表的 异或和（XOR sum）指对所有元素进行按位 XOR 运算的结果。如果列表中仅有一个元素，那么其 异或和 就等于该元素。 
//
// 
// 例如，[1,2,3,4] 的 异或和 等于 1 XOR 2 XOR 3 XOR 4 = 4 ，而 [3] 的 异或和 等于 3 。 
// 
//
// 给你两个下标 从 0 开始 计数的数组 arr1 和 arr2 ，两数组均由非负整数组成。 
//
// 根据每个 (i, j) 数对，构造一个由 arr1[i] AND arr2[j]（按位 AND 运算）结果组成的列表。其中 0 <= i < arr1.
//length 且 0 <= j < arr2.length 。 
//
// 返回上述列表的 异或和 。 
//
// 
//
// 示例 1： 
//
// 输入：arr1 = [1,2,3], arr2 = [6,5]
//输出：0
//解释：列表 = [1 AND 6, 1 AND 5, 2 AND 6, 2 AND 5, 3 AND 6, 3 AND 5] = [0,1,2,0,2,1]
// ，
//异或和 = 0 XOR 1 XOR 2 XOR 0 XOR 2 XOR 1 = 0 。 
//
// 示例 2： 
//
// 输入：arr1 = [12], arr2 = [4]
//输出：4
//解释：列表 = [12 AND 4] = [4] ，异或和 = 4 。
// 
//
// 
//
// 提示： 
//
// 
// 1 <= arr1.length, arr2.length <= 10⁵ 
// 0 <= arr1[i], arr2[j] <= 10⁹ 
// 
//
// Related Topics 位运算 数组 数学 
// 👍 44 👎 0

// (1 6) (1 5)
// (2 6) (2 5)
// (3 6) (3 5)

// (1 & 6) ^ (1 & 5) ^ (2 & 6) ^ (2 & 5) ^ (3 & 6) ^ (3 & 5) =
// 1 & (6 ^ 5) ^ 2 & (6 ^ 5) ^ 3 & (6 ^ 5) =
// (arr[0] & xorSum(arr2)) ^ (arr[1] & xorSum(arr2)) ^ (arr[2] & xorSum(arr2))

package leetcode.editor.cn;

public class FindXorSumOfAllPairsBitwiseAnd {

    public static void main(String[] args) {
        Solution solution = new FindXorSumOfAllPairsBitwiseAnd().new Solution();
        System.out.println(solution.getXORSum(new int[]{1, 2, 3}, new int[]{6, 5}));
        System.out.println(solution.getXORSum(new int[]{12}, new int[]{4}));
        System.out.println(solution.getXORSum(new int[]{818492001, 823729238, 2261353, 747144854, 478230859, 285970256, 774747711, 860954509, 245631564, 634746160}, new int[]{967900366, 340837476}));
    }

    //leetcode submit region begin(Prohibit modification and deletion)
    class Solution {

        // public int getXORSum(int[] arr1, int[] arr2) {
        //     int ans = 0;
        //     for (int i = 0; i < 31; i++) {
        //         int cnt1 = 0;
        //         for (int a1 : arr1) {
        //             cnt1 += (a1 >> i) & 1;
        //         }
        //         int cnt2 = 0;
        //         for (int a2 : arr2) {
        //             cnt2 += (a2 >> i) & 1;
        //         }
        //
        //         long count = (long) cnt1 * cnt2;
        //         if (count % 2 == 1) {
        //             ans |= (1 << i);
        //         }
        //     }
        //     return ans;
        // }


        // public int getXORSum(int[] arr1, int[] arr2) {
        //     // 先计算arr1的异或和
        //     int xorSum = 0;
        //     for (int x : arr1) {
        //         xorSum ^= x;
        //     }
        //
        //     // arr2的每个元素与arr1的异或和进行异或
        //     int ans = 0;
        //     for (int y : arr2) {
        //         ans ^= xorSum & y;
        //     }
        //     return ans;
        // }

        public int getXORSum(int[] arr1, int[] arr2) {
            int xor1 = 0;
            int xor2 = 0;
            for (int a1 : arr1) {
                xor1 ^= a1;
            }
            for (int a2 : arr2) {
                xor2 ^= a2;
            }
            return xor1 & xor2;
        }
    }
//leetcode submit region end(Prohibit modification and deletion)

}
