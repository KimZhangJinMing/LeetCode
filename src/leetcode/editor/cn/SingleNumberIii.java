//给你一个整数数组 nums，其中恰好有两个元素只出现一次，其余所有元素均出现两次。 找出只出现一次的那两个元素。你可以按 任意顺序 返回答案。 
//
// 你必须设计并实现线性时间复杂度的算法且仅使用常量额外空间来解决此问题。 
//
// 
//
// 示例 1： 
//
// 
//输入：nums = [1,2,1,3,2,5]
//输出：[3,5]
//解释：[5, 3] 也是有效的答案。
// 
//
// 示例 2： 
//
// 
//输入：nums = [-1,0]
//输出：[-1,0]
// 
//
// 示例 3： 
//
// 
//输入：nums = [0,1]
//输出：[1,0]
// 
//
// 
//
// 提示： 
//
// 
// 2 <= nums.length <= 3 * 10⁴ 
// -2³¹ <= nums[i] <= 2³¹ - 1 
// 除两个只出现一次的整数外，nums 中的其他数字都出现两次 
// 
//
// Related Topics 位运算 数组 
// 👍 956 👎 0


// 0011
// 0101
// 0110

package leetcode.editor.cn;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class SingleNumberIii {

    public static void main(String[] args) {
        Solution solution = new SingleNumberIii().new Solution();
        System.out.println(Arrays.toString(solution.singleNumber(new int[]{1, 2, 1, 3, 2, 5})));
        System.out.println(Arrays.toString(solution.singleNumber(new int[]{-1, 0})));
        System.out.println(Arrays.toString(solution.singleNumber(new int[]{0, 1})));
    }

    //leetcode submit region begin(Prohibit modification and deletion)
    class Solution {

        public int[] singleNumber(int[] nums) {
            Map<Integer, Integer> cnts = new HashMap<>();
            for (int num : nums) {
                cnts.put(num, cnts.getOrDefault(num, 0) + 1);
            }

            int[] ans = new int[2];
            int index = 0;
            for (Map.Entry<Integer, Integer> entry : cnts.entrySet()) {
                if (entry.getValue() == 1) {
                    ans[index++] = entry.getKey();
                }
            }
            return ans;
        }


        // public int[] singleNumber(int[] nums) {
        //     int xorAll = 0;
        //     for (int num : nums) {
        //         xorAll ^= num;
        //     }
        //
        //     int bit = Integer.numberOfTrailingZeros(xorAll);
        //
        //     int[] ans = new int[2];
        //     for (int num : nums) {
        //         // num右移bit位后,&1,分为'0'组和'1'组
        //         ans[(num >> bit) & 1] ^= num;
        //     }
        //     return ans;
        // }

        // public int[] singleNumber(int[] nums) {
        //     int xorAll = 0;
        //     for (int num : nums) {
        //         xorAll ^= num;
        //     }
        //
        //     int lowBit = xorAll & (-xorAll);
        //     int[] ans = new int[2];
        //     for (int num : nums) {
        //         if ((num & lowBit) == lowBit) {
        //             ans[0] ^= num;
        //         } else {
        //             ans[1] ^= num;
        //         }
        //     }
        //     return ans;
        // }


        // public int[] singleNumber(int[] nums) {
        //     int xorOfTwiceNumbers = 0;
        //     for (int num : nums) {
        //         xorOfTwiceNumbers ^= num;
        //     }
        //
        //     int lowBit = xorOfTwiceNumbers & (-xorOfTwiceNumbers);
        //     List<Integer> zeroList = new ArrayList<>();
        //     List<Integer> otherList = new ArrayList<>();
        //     for (int num : nums) {
        //         if ((num & lowBit) == lowBit) {
        //             otherList.add(num);
        //         } else {
        //             zeroList.add(num);
        //         }
        //     }
        //     int first = 0;
        //     for (Integer x : zeroList) {
        //         first ^= x;
        //     }
        //
        //     int second = 0;
        //     for (Integer y : otherList) {
        //         second ^= y;
        //     }
        //
        //     return new int[]{first, second};
        // }
    }
//leetcode submit region end(Prohibit modification and deletion)

}
