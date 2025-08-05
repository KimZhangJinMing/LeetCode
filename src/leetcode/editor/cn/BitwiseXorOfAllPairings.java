//给你两个下标从 0 开始的数组 nums1 和 nums2 ，两个数组都只包含非负整数。请你求出另外一个数组 nums3 ，包含 nums1 和 nums2
// 中 所有数对 的异或和（nums1 中每个整数都跟 nums2 中每个整数 恰好 匹配一次）。 
//
// 请你返回 nums3 中所有整数的 异或和 。 
//
// 
//
// 示例 1： 
//
// 输入：nums1 = [2,1,3], nums2 = [10,2,5,0]
//输出：13
//解释：
//一个可能的 nums3 数组是 [8,0,7,2,11,3,4,1,9,1,6,3] 。
//所有这些数字的异或和是 13 ，所以我们返回 13 。
// 
//
// 示例 2： 
//
// 输入：nums1 = [1,2], nums2 = [3,4]
//输出：0
//解释：
//所有数对异或和的结果分别为 nums1[0] ^ nums2[0] ，nums1[0] ^ nums2[1] ，nums1[1] ^ nums2[0] 和 
//nums1[1] ^ nums2[1] 。
//所以，一个可能的 nums3 数组是 [2,5,1,6] 。
//2 ^ 5 ^ 1 ^ 6 = 0 ，所以我们返回 0 。
// 
//
// 
//
// 提示： 
//
// 
// 1 <= nums1.length, nums2.length <= 10⁵ 
// 0 <= nums1[i], nums2[j] <= 10⁹ 
// 
//
// Related Topics 位运算 脑筋急转弯 数组 
// 👍 27 👎 0

// 2 10 2 2 2 5 2 0
// 1 10 1 2 1 5 1 0
// 3 10 3 2 3 5 3 0

package leetcode.editor.cn;

public class BitwiseXorOfAllPairings {

    public static void main(String[] args) {
        Solution solution = new BitwiseXorOfAllPairings().new Solution();
        System.out.println(solution.xorAllNums(new int[]{2, 1, 3}, new int[]{10, 2, 5, 0}));
        System.out.println(solution.xorAllNums(new int[]{1, 2}, new int[]{3, 4}));
    }

    //leetcode submit region begin(Prohibit modification and deletion)
    class Solution {
        public int xorAllNums(int[] nums1, int[] nums2) {
            int n1 = nums1.length;
            int n2 = nums2.length;
            int xorSum = 0;
            if (n1 % 2 == 1) {
                for (int num : nums2) {
                    xorSum ^= num;
                }
            }
            if (n2 % 2 == 1) {
                for (int num : nums1) {
                    xorSum ^= num;
                }
            }
            return xorSum;
        }
    }
//leetcode submit region end(Prohibit modification and deletion)

}
