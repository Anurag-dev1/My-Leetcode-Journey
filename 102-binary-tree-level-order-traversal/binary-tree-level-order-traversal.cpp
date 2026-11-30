/**
 * Definition for a binary tree node.
 * struct TreeNode {
 *     int val;
 *     TreeNode *left;
 *     TreeNode *right;
 *     TreeNode() : val(0), left(nullptr), right(nullptr) {}
 *     TreeNode(int x) : val(x), left(nullptr), right(nullptr) {}
 *     TreeNode(int x, TreeNode *left, TreeNode *right) : val(x), left(left), right(right) {}
 * };
 */
class Solution {
public:
    vector<vector<int>> levels;
    void dfs(TreeNode* root,int n){
        if(root == NULL)
        return ;

        if(n == levels.size())
        levels.push_back({});

        levels[n].push_back(root->val);
        dfs(root -> left , n+1);
        dfs(root -> right , n+1);
    }
    vector<vector<int>> levelOrder(TreeNode* root) {
        int n = 0;
        dfs(root , n);
        return levels;
    }
};