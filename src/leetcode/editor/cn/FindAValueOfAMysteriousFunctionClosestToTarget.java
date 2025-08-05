//
//
// Winston 构造了一个如上所示的函数 func 。他有一个整数数组 arr 和一个整数 target ，他想找到让 |func(arr, l, r) 
//- target| 最小的 l 和 r 。 
//
// 请你返回 |func(arr, l, r) - target| 的最小值。 
//
// 请注意， func 的输入参数 l 和 r 需要满足 0 <= l, r < arr.length 。 
//
// 
//
// 示例 1： 
//
// 输入：arr = [9,12,3,7,15], target = 5
//输出：2
//解释：所有可能的 [l,r] 数对包括 [[0,0],[1,1],[2,2],[3,3],[4,4],[0,1],[1,2],[2,3],[3,4],[0,
//2],[1,3],[2,4],[0,3],[1,4],[0,4]]， Winston 得到的相应结果为 [9,12,3,7,15,8,0,3,7,0,0,3,0
//,0,0] 。最接近 5 的值是 7 和 3，所以最小差值为 2 。
// 
//
// 示例 2： 
//
// 输入：arr = [1000000,1000000,1000000], target = 1
//输出：999999
//解释：Winston 输入函数的所有可能 [l,r] 数对得到的函数值都为 1000000 ，所以最小差值为 999999 。
// 
//
// 示例 3： 
//
// 输入：arr = [1,2,4,8,16], target = 0
//输出：0
// 
//
// 
//
// 提示： 
//
// 
// 1 <= arr.length <= 10^5 
// 1 <= arr[i] <= 10^6 
// 0 <= target <= 10^7 
// 
//
// Related Topics 位运算 线段树 数组 二分查找 
// 👍 70 👎 0

// arr[3] = arr[3]
// arr[2] = arr[2] & arr[3]
// arr[1] = arr[1] & arr[2] = arr[1] & arr[2] & arr[3]
// arr[0] = arr[0] & arr[1] = arr[0] & arr[1] & arr[2] & arr[3]


// 0001
// 0010
// 0000


package leetcode.editor.cn;

public class FindAValueOfAMysteriousFunctionClosestToTarget {

    public static void main(String[] args) {
        Solution solution = new FindAValueOfAMysteriousFunctionClosestToTarget().new Solution();
        System.out.println(solution.closestToTarget(new int[]{9, 12, 3, 7, 15}, 5));
        System.out.println(solution.closestToTarget(new int[]{1000000, 1000000, 1000000}, 1));
        System.out.println(solution.closestToTarget(new int[]{1, 2, 4, 8, 16}, 0));
        System.out.println(solution.closestToTarget(new int[]{70, 15, 21, 96}, 4));
        System.out.println(solution.closestToTarget(new int[]{5, 89, 79, 44, 45, 79}, 965));
    }

    //leetcode submit region begin(Prohibit modification and deletion)
    class Solution {

        public int closestToTarget(int[] arr, int target) {
            int ans = Integer.MAX_VALUE;
            for (int i = 0; i < arr.length; i++) {
                int x = arr[i];
                ans = Math.min(ans, Math.abs(x - target));
                for (int j = i - 1; j >= 0 && (x & arr[j]) != arr[j]; j--) {
                    arr[j] &= x;
                    ans = Math.min(ans, Math.abs(arr[j] - target));
                }
            }
            return ans;
        }

        // public int closestToTarget(int[] arr, int target) {
        //     int ans = Integer.MAX_VALUE;
        //     Set<Integer> prevs = new HashSet<>();
        //
        //     for (int num : arr) {
        //         Set<Integer> currents = new HashSet<>();
        //         currents.add(num);
        //
        //         for (Integer prev : prevs) {
        //             currents.add(num & prev);
        //         }
        //
        //         for (Integer current : currents) {
        //             ans = Math.min(ans, Math.abs(target - current));
        //         }
        //
        //         prevs = currents;
        //     }
        //     return ans;
        // }


        //     public int closestToTarget(int[] arr, int target) {
        //     int andSum = Integer.MAX_VALUE;
        //     int left = 0;
        //     int bottom = 0;
        //     int ans = Integer.MAX_VALUE;
        //     for (int right = 0; right < arr.length; right++) {
        //         andSum &= arr[right];
        //         //  参加与运算的数越多,与运算的结果不变或者越小
        //         //  当缩小左边界的时候,参与的数变少,与运算的结果会变大,所以while的判断条件应该是<
        //         while (left <= right && (arr[left] & andSum) < target) {
        //             ans = Math.min(ans, Math.abs(target - (arr[left] & andSum)));
        //             // 缩小左边界
        //             left++;
        //             if (left > bottom) {
        //                 // 重新构建栈
        //                 for (int i = right - 1; i >= left; i--) {
        //                     arr[i] &= arr[i + 1];
        //                 }
        //                 bottom = right;
        //                 andSum = Integer.MAX_VALUE;
        //             }
        //         }
        //         if (left <= right) {
        //             ans = Math.min(ans, Math.abs(target - (arr[left] & andSum)));
        //         }
        //     }
        //     return ans;
        // }
    }
//leetcode submit region end(Prohibit modification and deletion)

}
