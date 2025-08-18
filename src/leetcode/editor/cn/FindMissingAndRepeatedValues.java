//给你一个下标从 0 开始的二维整数矩阵 grid，大小为 n * n ，其中的值在 [1, n²] 范围内。除了 a 出现 两次，b 缺失 之外，每个整数都
// 恰好出现一次 。 
//
// 任务是找出重复的数字a 和缺失的数字 b 。 
//
// 返回一个下标从 0 开始、长度为 2 的整数数组 ans ，其中 ans[0] 等于 a ，ans[1] 等于 b 。 
//
// 
//
// 示例 1： 
//
// 
//输入：grid = [[1,3],[2,2]]
//输出：[2,4]
//解释：数字 2 重复，数字 4 缺失，所以答案是 [2,4] 。
// 
//
// 示例 2： 
//
// 
//输入：grid = [[9,1,7],[8,9,2],[3,4,6]]
//输出：[9,5]
//解释：数字 9 重复，数字 5 缺失，所以答案是 [9,5] 。
// 
//
// 
//
// 提示： 
//
// 
// 2 <= n == grid.length == grid[i].length <= 50 
// 1 <= grid[i][j] <= n * n 
// 对于所有满足1 <= x <= n * n 的 x ，恰好存在一个 x 与矩阵中的任何成员都不相等。 
// 对于所有满足1 <= x <= n * n 的 x ，恰好存在一个 x 与矩阵中的两个成员相等。 
// 除上述的两个之外，对于所有满足1 <= x <= n * n 的 x ，都恰好存在一对 i, j 满足 0 <= i, j <= n - 1 且 
//grid[i][j] == x 。 
// 
//
// Related Topics 数组 哈希表 数学 矩阵 
// 👍 30 👎 0


package leetcode.editor.cn;

import java.util.Arrays;

public class FindMissingAndRepeatedValues {

    public static void main(String[] args) {
        Solution solution = new FindMissingAndRepeatedValues().new Solution();
        System.out.println(Arrays.toString(solution.findMissingAndRepeatedValues(new int[][]{{1, 3}, {2, 2}})));
        System.out.println(Arrays.toString(solution.findMissingAndRepeatedValues(new int[][]{{9, 1, 7}, {8, 9, 2}, {3, 4, 6}})));
    }

    //leetcode submit region begin(Prohibit modification and deletion)
    class Solution {


        public int[] findMissingAndRepeatedValues(int[][] grid) {
            int n = grid.length;
            int xorAll = 0;
            for (int[] row : grid) {
                for (int x : row) {
                    xorAll ^= x;
                }
            }

            // 额外计算1 ~ n*n 的异或结果
            // xorAll ^= n % 2 > 0 ? 1 : n * n;
            for (int i = 1; i <= n * n; i++) {
                xorAll ^= i;
            }

            int bit = Integer.numberOfTrailingZeros(xorAll);
            int[] ans = new int[2];
            for (int[] row : grid) {
                for (int x : row) {
                    ans[(x >> bit) & 1] ^= x;
                }
            }

            // 额外对1 ~ n*n 进行分组
            for (int i = 1; i <= n * n; i++) {
                ans[(i >> bit) & 1] ^= i;
            }

            // 题目对ans的顺序有要求,遍历一次数组,确定哪个是ans[0],哪个是ans[1]
            for (int[] row : grid) {
                for (int x : row) {
                    if (x == ans[0]) {
                        return ans;
                    }
                }
            }

            return new int[]{ans[1], ans[0]};
        }

        /**
         * 时间复杂度: O(n^2)
         *
         * @param grid
         * @return
         */
        // public int[] findMissingAndRepeatedValues(int[][] grid) {
        //     int n = grid.length;
        //     int[] cnts = new int[n * n + 1];
        //     for (int[] arr : grid) {
        //         for (int num : arr) {
        //             cnts[num]++;
        //         }
        //     }
        //
        //     int[] ans = new int[2];
        //     for (int i = 1; i < cnts.length; i++) {
        //         if (cnts[i] == 2) {
        //             ans[0] = i;
        //         } else if (cnts[i] == 0) {
        //             ans[1] = i;
        //         }
        //     }
        //     return ans;
        // }
    }
//leetcode submit region end(Prohibit modification and deletion)

}
