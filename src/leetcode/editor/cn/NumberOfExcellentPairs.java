//给你一个下标从 0 开始的正整数数组 nums 和一个正整数 k 。 
//
// 如果满足下述条件，则数对 (num1, num2) 是 优质数对 ： 
//
// 
// num1 和 num2 都 在数组 nums 中存在。 
// num1 OR num2 和 num1 AND num2 的二进制表示中值为 1 的位数之和大于等于 k ，其中 OR 是按位 或 操作，而 AND 是按
//位 与 操作。 
// 
//
// 返回 不同 优质数对的数目。 
//
// 如果 a != c 或者 b != d ，则认为 (a, b) 和 (c, d) 是不同的两个数对。例如，(1, 2) 和 (2, 1) 不同。 
//
// 注意：如果 num1 在数组中至少出现 一次 ，则满足 num1 == num2 的数对 (num1, num2) 也可以是优质数对。 
//
// 
//
// 示例 1： 
//
// 
//输入：nums = [1,2,3,1], k = 3
//输出：5
//解释：有如下几个优质数对：
//- (3, 3)：(3 AND 3) 和 (3 OR 3) 的二进制表示都等于 (11) 。值为 1 的位数和等于 2 + 2 = 4 ，大于等于 k = 
//3 。
//- (2, 3) 和 (3, 2)： (2 AND 3) 的二进制表示等于 (10) ，(2 OR 3) 的二进制表示等于 (11) 。值为 1 的位数和等
//于 1 + 2 = 3 。
//- (1, 3) 和 (3, 1)： (1 AND 3) 的二进制表示等于 (01) ，(1 OR 3) 的二进制表示等于 (11) 。值为 1 的位数和等
//于 1 + 2 = 3 。
//所以优质数对的数目是 5 。 
//
// 示例 2： 
//
// 
//输入：nums = [5,1,1], k = 10
//输出：0
//解释：该数组中不存在优质数对。
// 
//
// 
//
// 提示： 
//
// 
// 1 <= nums.length <= 10⁵ 
// 1 <= nums[i] <= 10⁹ 
// 1 <= k <= 60 
// 
//
// Related Topics 位运算 数组 哈希表 二分查找 
// 👍 48 👎 0


// 0010
// 0011

// 0011
// 0010

package leetcode.editor.cn;

import java.util.HashSet;
import java.util.Set;

public class NumberOfExcellentPairs {

    public static void main(String[] args) {
        Solution solution = new NumberOfExcellentPairs().new Solution();
        System.out.println(solution.countExcellentPairs(new int[]{1, 2, 3, 1}, 3));
        System.out.println(solution.countExcellentPairs(new int[]{5, 1, 1}, 10));
        System.out.println(solution.countExcellentPairs(new int[]{1, 2, 3, 1, 536870911}, 3));
    }

    //leetcode submit region begin(Prohibit modification and deletion)
    class Solution {

        public long countExcellentPairs(int[] nums, int k) {
            Set<Integer> uniqueNums = new HashSet<>();
            int[] cnts = new int[30];
            for (int num : nums) {
                if (uniqueNums.add(num)) {
                    int bitCount = Integer.bitCount(num);
                    // key为nums中每个元素中二进制1的位数,value为nums中位数为bitCount的元素个数
                    cnts[bitCount]++;
                }
            }

            int s = 0;
            for (int i = k; i < 30; i++) {
                s += cnts[i];
            }
            long ans = 0;
            for (int x = 0; x < 30; x++) {
                ans += (long) cnts[x] * s;
                int y = k - 1 - x;
                if (y >= 0 && y < 30) {
                    s += cnts[y];
                }
            }
            return ans;
        }

        // public long countExcellentPairs(int[] nums, int k) {
        //     Set<Integer> uniqueNums = new HashSet<>();
        //     Map<Integer, Integer> cnts = new HashMap<>();
        //     for (int num : nums) {
        //         // 利用Set去重,没有去重处理,如果数组中有重复元素会导致计算重复的数对
        //         if (uniqueNums.add(num)) {
        //             int bitCount = Integer.bitCount(num);
        //             // key为nums中每个元素中二进制1的位数,value为nums中位数为bitCount的元素个数
        //             cnts.put(bitCount, cnts.getOrDefault(bitCount, 0) + 1);
        //         }
        //     }
        //
        //     long ans = 0;
        //     for (Map.Entry<Integer, Integer> x : cnts.entrySet()) {
        //         for (Map.Entry<Integer, Integer> y : cnts.entrySet()) {
        //             if (x.getKey() + y.getKey() >= k) {
        //                 ans += (long) x.getValue() * y.getValue();
        //             }
        //         }
        //     }
        //     return ans;
        // }

        // public long countExcellentPairs(int[] nums, int k) {
        //     // 去重,没有去重处理,如果数组中有重复元素会导致计算重复的数对
        //     Set<Integer> uniqueNums = new HashSet<>();
        //     for (int num : nums) {
        //         uniqueNums.add(num);
        //     }
        //
        //     int n = uniqueNums.size();
        //     // 计算数组中每个元素的二进制表示中值为 1 的位数
        //     // 整数最多也就32个1,比如[1,2,3,1]对应的bit为[1,1,2,1]
        //     int[] bits = new int[n];
        //     for (int i = 0; i < n; i++) {
        //         bits[i] = Integer.bitCount(nums[i]);
        //     }
        //
        //     // 记录bits中每个元素出现的次数,比如1出现的次数是3,对应的数字为1,2,1
        //     int[] freq = new int[33];
        //     for (int bit : bits) {
        //         freq[bit]++;
        //     }
        //
        //     // 计算优质数对的数量
        //     long ans = 0;
        //     for (int i = 0; i < freq.length; i++) {
        //         for (int j = 0; j < freq.length; j++) {
        //             if (i + j >= k) {
        //                 ans += (long) freq[i] * freq[j];
        //             }
        //         }
        //     }
        //     return ans;
        // }
    }
//leetcode submit region end(Prohibit modification and deletion)

}
