//集合 s 包含从 1 到 n 的整数。不幸的是，因为数据错误，导致集合里面某一个数字复制了成了集合里面的另外一个数字的值，导致集合 丢失了一个数字 并且 有
//一个数字重复 。 
//
// 给定一个数组 nums 代表了集合 S 发生错误后的结果。 
//
// 请你找出重复出现的整数，再找到丢失的整数，将它们以数组的形式返回。 
//
// 
//
// 示例 1： 
//
// 
//输入：nums = [1,2,2,4]
//输出：[2,3]
// 
//
// 示例 2： 
//
// 
//输入：nums = [1,1]
//输出：[1,2]
// 
//
// 
//
// 提示： 
//
// 
// 2 <= nums.length <= 10⁴ 
// 1 <= nums[i] <= 10⁴ 
// 
//
// Related Topics 位运算 数组 哈希表 排序 
// 👍 392 👎 0


package leetcode.editor.cn;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class SetMismatch {

    public static void main(String[] args) {
        Solution solution = new SetMismatch().new Solution();
        System.out.println(Arrays.toString(solution.findErrorNums(new int[]{1, 2, 2, 4})));
        System.out.println(Arrays.toString(solution.findErrorNums(new int[]{1, 1})));
        System.out.println(Arrays.toString(solution.findErrorNums(new int[]{3, 2, 3, 4, 6, 5})));
    }

    //leetcode submit region begin(Prohibit modification and deletion)
    class Solution {

        // public int[] findErrorNums(int[] nums) {
        //     Arrays.sort(nums);
        //     int n = nums.length;
        //     int prev = 0;
        //     int[] ans = new int[2];
        //     for (int curr : nums) {
        //         if (curr == prev) {
        //             // 当前元素和前一个元素相等,则是重复的元素
        //             ans[0] = curr;
        //         } else if (curr - prev == 2) {
        //             // 当前元素和前一个元素相差2,则是丢失的元素)(1,n区间的时候)
        //             ans[1] = curr - 1;
        //         }
        //         prev = curr;
        //     }
        //     // 丢失的元素是1的情况
        //     if (nums[0] != 1) {
        //         ans[1] = 1;
        //     }
        //     // 丢失的元素是n的情况
        //     if (nums[n - 1] != n) {
        //         ans[1] = n;
        //     }
        //     return ans;
        // }

        public int[] findErrorNums(int[] nums) {
            int n = nums.length;
            Map<Integer, Integer> cnts = new HashMap<>();
            for (int num : nums) {
                cnts.put(num, cnts.getOrDefault(num, 0) + 1);
            }
            int[] ans = new int[2];
            for (int i = 1; i <= n; i++) {
                Integer value = cnts.get(i);
                if (value == null) {
                    ans[1] = i;
                } else if (value == 2) {
                    ans[0] = i;
                }
            }
            return ans;
        }

        // public int[] findErrorNums(int[] nums) {
        //     int n = nums.length;
        //     int[] cnts = new int[n + 1];
        //
        //     for (int num : nums) {
        //         cnts[num]++;
        //     }
        //
        //     int[] ans = new int[2];
        //     for (int i = 0; i < cnts.length; i++) {
        //         if (cnts[i] == 2) {
        //             ans[0] = i;
        //         } else if (cnts[i] == 0) {
        //             ans[1] = i;
        //         }
        //     }
        //
        //     return ans;
        // }


        // public int[] findErrorNums(int[] nums) {
        //     int n = nums.length;
        //     int xorAll = 0;
        //     for (int num : nums) {
        //         xorAll ^= num;
        //     }
        //     for (int i = 1; i <= n; i++) {
        //         xorAll ^= i;
        //     }
        //
        //     int bit = Integer.numberOfTrailingZeros(xorAll);
        //
        //     int[] ans = new int[2];
        //     for (int num : nums) {
        //         ans[(num >> bit) & 1] ^= num;
        //     }
        //     for (int i = 1; i <= n; i++) {
        //         ans[(i >> bit) & 1] ^= i;
        //     }
        //
        //     for (int num : nums) {
        //         if (num == ans[0]) {
        //             return ans;
        //         }
        //     }
        //
        //     return new int[]{ans[1], ans[0]};
        // }
    }
//leetcode submit region end(Prohibit modification and deletion)

}
