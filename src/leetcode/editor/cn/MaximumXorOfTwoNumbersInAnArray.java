//给你一个整数数组 nums ，返回 nums[i] XOR nums[j] 的最大运算结果，其中 0 ≤ i ≤ j < n 。 
//
// 
//
// 
// 
// 示例 1： 
// 
// 
//
// 
//输入：nums = [3,10,5,25,2,8]
//输出：28
//解释：最大运算结果是 5 XOR 25 = 28. 
//
// 示例 2： 
//
// 
//输入：nums = [14,70,53,83,49,91,36,80,92,51,66,70]
//输出：127
// 
//
// 
//
// 提示： 
//
// 
// 1 <= nums.length <= 2 * 10⁵ 
// 0 <= nums[i] <= 2³¹ - 1 
// 
//
// Related Topics 位运算 字典树 数组 哈希表 
// 👍 725 👎 0

// 3  3 10
// 10 5 5
// 0011 0011 1010
// 1010 0101 0101
// 1001 0110 1111

package leetcode.editor.cn;

import java.util.HashSet;
import java.util.Set;

public class MaximumXorOfTwoNumbersInAnArray {

    public static void main(String[] args) {
        Solution solution = new MaximumXorOfTwoNumbersInAnArray().new Solution();
        System.out.println(solution.findMaximumXOR(new int[]{3, 10, 5, 25, 2, 8}));
        System.out.println(solution.findMaximumXOR(new int[]{14, 70, 53, 83, 49, 91, 36, 80, 92, 51, 66, 70}));
    }


    //leetcode submit region begin(Prohibit modification and deletion)
    class Solution {


        public int findMaximumXOR(int[] nums) {
            int mark = 0;
            int ans = 0;
            for (int i = 31; i >= 0; i--) {
                Set<Integer> high = new HashSet<>();
                mark |= (1 << i);
                int newAns = ans | (1 << i);
                for (int num : nums) {
                    int x = num & mark;
                    if (high.contains(newAns ^ x)) {
                        ans = newAns;
                        break;
                    }
                    high.add(x);
                }
            }
            return ans;
        }

        // public int findMaximumXOR(int[] nums) {
        //     int x = 0;// 用于存储最终的最大异或结果，初始为 0
        //     // 从最高位到最低位依次确定每一位
        //     for (int i = 31; i >= 0; i--) {
        //         // 将数组元素的高位加入集合中
        //         // 遍历数组，将每个数右移 k 位后的值（即保留从高位到第 k 位的部分）存入集合
        //         Set<Integer> high = new HashSet<>();
        //         for (int num : nums) {
        //             high.add(num >> i);
        //         }
        //
        //         // 尝试将当前位（第 k 位）设为 1，构造新的候选值 xNext
        //         int xNext = (x << 1) | 1;
        //         boolean found = false;
        //
        //         // 再次遍历数组，验证是否存在两个数，异或后能得到 xNext（当前位及更高位匹配）
        //         for (int num : nums) {
        //             // 若集合中存在 num >> k 与 xNext 异或后的值，说明存在符合条件的数对
        //             if (high.contains(xNext ^ (num >> i))) {
        //                 found = true;
        //                 break;
        //             }
        //         }
        //
        //         if (found) {
        //             // 如果找到符合条件的数对，说明当前位可以设为 1，更新 x 为 xNext
        //             x = xNext;
        //         } else {
        //             // 没找到则当前位设为 0，x 保持当前值左移一位（即 x = x * 2 ）
        //             x = xNext - 1;
        //         }
        //     }
        //     return x;// 返回最终构造出的最大异或结果
        // }

        // public int findMaximumXOR(int[] nums) {
        //     TrieNode root = new TrieNode();
        //     int max = 0;
        //     for (int num : nums) {
        //         insert(root, num);
        //         max = Math.max(max, query(root, num));
        //     }
        //     return max;
        // }
        //
        // class TrieNode {
        //     TrieNode[] children = new TrieNode[2];
        // }
        //
        //
        // public void insert(TrieNode root, int num) {
        //     TrieNode node = root;
        //     for (int i = 31; i >= 0; i--) {
        //         int bit = (num >> i) & 1;
        //         if (node.children[bit] == null) {
        //             node.children[bit] = new TrieNode();
        //         }
        //         node = node.children[bit];
        //     }
        // }
        //
        //
        // public int query(TrieNode root, int num) {
        //     TrieNode node = root;
        //     int ans = 0;
        //     for (int i = 31; i >= 0; i--) {
        //         int bit = (num >> i) & 1;
        //         if (node.children[1 - bit] != null) {
        //             bit = 1 - bit;
        //             ans |= (1 << i);
        //         }
        //         node = node.children[bit];
        //     }
        //     return ans;
        // }
    }
//leetcode submit region end(Prohibit modification and deletion)

}
