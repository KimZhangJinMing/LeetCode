//给你一个数组 nums 和一个整数 k 。你需要找到 nums 的一个 子数组 ，满足子数组中所有元素按位或运算 OR 的值与 k 的 绝对差 尽可能 小 
//。换言之，你需要选择一个子数组 nums[l..r] 满足 |k - (nums[l] OR nums[l + 1] ... OR nums[r])| 最小。 
//
//
// 请你返回 最小 的绝对差值。 
//
// 子数组 是数组中连续的 非空 元素序列。 
//
// 
//
// 示例 1： 
//
// 
// 输入：nums = [1,2,4,5], k = 3 
// 
//
// 输出：0 
//
// 解释： 
//
// 子数组 nums[0..1] 的按位 OR 运算值为 3 ，得到最小差值 |3 - 3| = 0 。 
//
// 示例 2： 
//
// 
// 输入：nums = [1,3,1,3], k = 2 
// 
//
// 输出：1 
//
// 解释： 
//
// 子数组 nums[1..1] 的按位 OR 运算值为 3 ，得到最小差值 |3 - 2| = 1 。 
//
// 示例 3： 
//
// 
// 输入：nums = [1], k = 10 
// 
//
// 输出：9 
//
// 解释： 
//
// 只有一个子数组，按位 OR 运算值为 1 ，得到最小差值 |10 - 1| = 9 。 
//
// 
//
// 提示： 
//
// 
// 1 <= nums.length <= 10⁵ 
// 1 <= nums[i] <= 10⁹ 
// 1 <= k <= 10⁹ 
// 
//
// Related Topics 位运算 线段树 数组 二分查找 
// 👍 58 👎 0


// 0011
// 0110
// 1001
//


package leetcode.editor.cn;

public class FindSubarrayWithBitwiseOrClosestToK {

    public static void main(String[] args) {
        Solution solution = new FindSubarrayWithBitwiseOrClosestToK().new Solution();
        System.out.println(solution.minimumDifference(new int[]{1, 2, 4, 5}, 3));
        System.out.println(solution.minimumDifference(new int[]{1, 3, 1, 3}, 2));
        System.out.println(solution.minimumDifference(new int[]{1}, 10));
        System.out.println(solution.minimumDifference(new int[]{6}, 2));
        System.out.println(solution.minimumDifference(new int[]{1, 10, 6}, 7));
    }

    //leetcode submit region begin(Prohibit modification and deletion)
    class Solution {
        public int minimumDifference(int[] nums, int k) {
            int n = nums.length;
            int ans = Integer.MAX_VALUE;
            for (int i = 0; i < n; i++) {
                int x = nums[i]; // 每个元素也是单独的子数组
                ans = Math.min(ans, Math.abs(x - k));
                for (int j = i - 1; j >= 0 && (nums[j] | x) != nums[j]; j--) {
                    // nums[3] = nums[3]
                    // nums[2] = nums[2] | nums[3]
                    // nums[1] = nums[1] | nums[2] = nums[1] | nums[2] | nums[3]
                    // nums[0] = nums[0] | nums[1] = nums[0] | nums[1] | nums[2] | nums[3]
                    nums[j] |= x;
                    ans = Math.min(ans, Math.abs(nums[j] - k));
                }
            }
            return ans;
        }


        /**
         * 哈希表
         */
        // public int minimumDifference(int[] nums, int k) {
        //     // 保存上一个元素结尾的所有连续子数组的或值,确保子数组的连续性
        //     Set<Integer> prevOrs = new HashSet<>();
        //     // 因为要求的是最小值,初始值应该设置为正无穷大.如果初始值为0,会导致判断错误
        //     int ans = Integer.MAX_VALUE;
        //     for (int num : nums) {
        //         // 保存以当前元素结尾的或值
        //         Set<Integer> currentOrs = new HashSet<>();
        //         currentOrs.add(num);// 单独以当前元素作为子数组
        //
        //         // 计算所有包含当前元素的子数组的或值
        //         for (Integer prevOr : prevOrs) {
        //             int newOr = prevOr | num;
        //             currentOrs.add(newOr);
        //         }
        //
        //         // 更新最小差值
        //         for (Integer currentOr : currentOrs) {
        //             ans = Math.min(ans, Math.abs(k - currentOr));
        //         }
        //
        //         // 只保留以当前元素结尾的或值，丢弃之前的状态
        //         prevOrs = currentOrs;
        //     }
        //     return ans;
        // }


        /**
         * 滑动窗口
         */
        // public int minimumDifference(int[] nums, int k) {
        //     int n = nums.length;
        //     int left = 0;
        //     int rightOr = 0;
        //     int ans = Integer.MAX_VALUE;
        //     int bottom = 0;
        //     for (int right = 0; right < n; right++) {
        //         rightOr |= nums[right];
        //         // 这里必须把栈的结果存放在nums中,虽然会替换掉原来nums的元素,但是如果不使用nums来存放栈的结果,这里的判断条件没法写
        //         // 这里left <= right是为了控制left的边界.可以=的原因是可能数组只有一个元素,或者数组开始循环时,left和right都为0
        //         // 当判断到(nums[left] | rightOr) > k时,以当前的right为边界,计算左边的或值和右边的rightOr
        //         while (left <= right && (nums[left] | rightOr) >= k) {
        //             // 窗口一直向右滑动,直到窗口中的元素大于k,尝试收缩左边界,找出最小的差值
        //             ans = Math.min(ans, Math.abs(k - (nums[left] | rightOr)));
        //             // 收缩左边界
        //             left++;
        //             // 当左边界大于bottom时,说明栈已经空了,需要重新构建栈
        //             // 前面计算的rightOr值也已经用完了,下一次滑动右边界时,需要重新计算
        //             if (left > bottom) {
        //                 // 构建栈
        //                 for (int i = right - 1; i >= left; i--) {
        //                     // nums[0] = nums[0] | nums[1] = nums[0] | nums[1] | nums[2] | nums[3]
        //                     // nums[1] = nums[1] | nums[2] = nums[1] | nums[2] | nums[3]
        //                     // nums[2] = nums[2] | nums[3]
        //                     // nums[3] = nums[3]
        //                     nums[i] |= nums[i + 1];
        //                 }
        //                 bottom = right;
        //                 rightOr = 0;
        //             }
        //         }
        //         // 当数组只有一个元素时,或者不满足上面的while执行条件时,也要求出最小的差值,所以这里的条件不可或缺
        //         // left = right的情况与上面相同
        //         if (left <= right) {
        //             ans = Math.min(ans, Math.abs(k - (nums[left] | rightOr)));
        //         }
        //     }
        //     return ans;
        // }


        // public int minimumDifference(int[] nums, int k) {
        //     int n = nums.length;
        //     int min = Integer.MAX_VALUE;
        //     for (int left = 0; left < n; left++) {
        //         int orSum = 0;
        //         for (int right = left; right < n; right++) {
        //             orSum |= nums[right];
        //             if (Math.abs(k - orSum) < min) {
        //                 min = Math.abs(k - orSum);
        //             }
        //         }
        //     }
        //     return min;
        // }
    }
//leetcode submit region end(Prohibit modification and deletion)

}
