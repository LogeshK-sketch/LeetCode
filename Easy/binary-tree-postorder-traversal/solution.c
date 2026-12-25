/**
 * Definition for a binary tree node.
 * struct TreeNode {
 *     int val;
 *     struct TreeNode *left;
 *     struct TreeNode *right;
 * };
 */
/**
 * Note: The returned array must be malloced, assume caller calls free().
 */

 void postorder(struct TreeNode* root, int* arr, int* i){
    if (root == NULL) return;

    postorder(root->left,arr,i);
    postorder(root->right,arr,i);
    arr[(*i)++] = root->val;
}

int* postorderTraversal(struct TreeNode* root, int* returnSize) {
    int* arr = (int*)malloc(1000*sizeof(int));
    int i = 0;
    postorder(root, arr, &i);
    *returnSize = i;
    return arr;
}
