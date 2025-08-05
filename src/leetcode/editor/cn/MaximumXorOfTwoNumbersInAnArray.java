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

public class MaximumXorOfTwoNumbersInAnArray {

    public static void main(String[] args) {
        Solution solution = new MaximumXorOfTwoNumbersInAnArray().new Solution();
        System.out.println(solution.findMaximumXOR(new int[]{3, 10, 5, 25}));
    }


    //leetcode submit region begin(Prohibit modification and deletion)
    class Solution {


        public int findMaximumXOR(int[] nums) {
            TrieNode root = new TrieNode();
            // insert(root, 5);
            // insert(root,25);
            // insert(root,5);
            // return query(root, 25);
            int max = 0;
            for (int num : nums) {
                insert(root, num);
                max = Math.max(max, query(root, num));
            }
            return max;
        }

        class TrieNode {
            TrieNode[] children = new TrieNode[2];
        }


        public void insert(TrieNode root, int num) {
            TrieNode node = root;
            for (int i = 0; i < 32; i++) {
                int bit = (num >> i) & 1;
                if (node.children[bit] == null) {
                    node.children[bit] = new TrieNode();
                }
                node = node.children[bit];
            }
        }


        public int query(TrieNode root, int num) {
            TrieNode node = root;
            int ans = 0;
            for (int i = 0; i < 32; i++) {
                int bit = (num >> i) & 1;
                if (node.children[1 - bit] != null) {
                    bit = 1 - bit;
                    ans |= (1 << i);
                }
                node = node.children[bit];
                if (node == null) {
                    break;
                }
            }
            return ans;
        }
    }
//leetcode submit region end(Prohibit modification and deletion)

}
