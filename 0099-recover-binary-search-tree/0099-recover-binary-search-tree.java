class Solution {
    private TreeNode first;
    private TreeNode mid;
    private TreeNode last;
    private TreeNode prev;

    public void recoverTree(TreeNode root) {
        first = mid = last = null;
        prev = new TreeNode(Integer.MIN_VALUE);
        inorder(root);
        if (first != null && last != null) {
            int val = first.val;
            first.val = last.val;
            last.val = val;
        } else if (first != null && mid != null) {
            int val = first.val;
            first.val = mid.val;
            mid.val = val;
        }
    }

    private void inorder(TreeNode root) {
        if (root == null)
            return;
        inorder(root.left);
        if (prev != null && prev.val > root.val) {
            if (first == null) {
                first = prev;
                mid = root;
            } else {
                last = root;
            }
        }
        prev = root;
        inorder(root.right);
    }
}