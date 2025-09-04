package com.gxj.leetcode.tree;

import java.util.*;

// 二叉树节点定义
class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;

    TreeNode() {}

    TreeNode(int val) {
        this.val = val;
    }

    TreeNode(int val, TreeNode left, TreeNode right) {
        this.val = val;
        this.left = left;
        this.right = right;
    }
}

public class BinaryTreeTraversal {

    /**
     * 前序遍历 (根-左-右)
     * 递归实现
     */
    public List<Integer> preorderTraversal(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        preorderHelper(root, result);
        return result;
    }

    private void preorderHelper(TreeNode node, List<Integer> result) {
        // 递归终止条件：节点为空
        if (node == null) {
            return;
        }

        // 1. 访问根节点
        result.add(node.val);

        // 2. 递归遍历左子树
        preorderHelper(node.left, result);

        // 3. 递归遍历右子树
        preorderHelper(node.right, result);
    }

    /**
     * 前序遍历 (根-左-右)
     * 迭代实现（使用栈）
     */
    public List<Integer> preorderTraversalIterative(TreeNode root) {
        List<Integer> result = new ArrayList<>();

        // 边界条件检查
        if (root == null) {
            return result;
        }

        // 1. 创建栈用于存储节点
        Stack<TreeNode> stack = new Stack<>();

        // 2. 将根节点压入栈
        stack.push(root);

        // 3. 当栈不为空时，循环处理
        while (!stack.isEmpty()) {
            // 4. 弹出栈顶节点并访问
            TreeNode node = stack.pop();
            result.add(node.val);

            // 5. 先将右子节点压入栈（后访问）
            if (node.right != null) {
                stack.push(node.right);
            }

            // 6. 再将左子节点压入栈（先访问）
            if (node.left != null) {
                stack.push(node.left);
            }
        }

        return result;
    }

    /**
     * 中序遍历 (左-根-右)
     * 递归实现
     */
    public List<Integer> inorderTraversal(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        inorderHelper(root, result);
        return result;
    }

    private void inorderHelper(TreeNode node, List<Integer> result) {
        // 递归终止条件：节点为空
        if (node == null) {
            return;
        }

        // 1. 递归遍历左子树
        inorderHelper(node.left, result);

        // 2. 访问根节点
        result.add(node.val);

        // 3. 递归遍历右子树
        inorderHelper(node.right, result);
    }

    /**
     * 中序遍历 (左-根-右)
     * 迭代实现（使用栈）
     */
    public List<Integer> inorderTraversalIterative(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        Stack<TreeNode> stack = new Stack<>();
        TreeNode current = root;

        // 1. 当前节点不为空或栈不为空时继续循环
        while (current != null || !stack.isEmpty()) {
            // 2. 一直向左走到底，将路径上的节点都压入栈
            while (current != null) {
                stack.push(current);
                current = current.left;
            }

            // 3. 弹出栈顶节点并访问
            current = stack.pop();
            result.add(current.val);

            // 4. 转向右子树
            current = current.right;
        }

        return result;
    }

    /**
     * 后序遍历 (左-右-根)
     * 递归实现
     */
    public List<Integer> postorderTraversal(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        postorderHelper(root, result);
        return result;
    }

    private void postorderHelper(TreeNode node, List<Integer> result) {
        // 递归终止条件：节点为空
        if (node == null) {
            return;
        }

        // 1. 递归遍历左子树
        postorderHelper(node.left, result);

        // 2. 递归遍历右子树
        postorderHelper(node.right, result);

        // 3. 访问根节点
        result.add(node.val);
    }

    /**
     * 后序遍历 (左-右-根)
     * 迭代实现（使用栈）
     */
    public List<Integer> postorderTraversalIterative(TreeNode root) {
        List<Integer> result = new ArrayList<>();

        // 边界条件检查
        if (root == null) {
            return result;
        }

        Stack<TreeNode> stack = new Stack<>();
        TreeNode lastVisited = null;
        TreeNode current = root;

        while (current != null || !stack.isEmpty()) {
            // 1. 一直向左走到底，将路径上的节点都压入栈
            if (current != null) {
                stack.push(current);
                current = current.left;
            } else {
                // 2. 查看栈顶节点
                TreeNode peekNode = stack.peek();

                // 3. 如果右子树存在且未被访问过，则转向右子树
                if (peekNode.right != null && lastVisited != peekNode.right) {
                    current = peekNode.right;
                } else {
                    // 4. 否则访问栈顶节点
                    result.add(peekNode.val);
                    lastVisited = stack.pop();
                }
            }
        }

        return result;
    }

    /**
     * 层序遍历（广度优先搜索）
     * 使用队列实现
     */
    public List<Integer> levelOrderTraversal(TreeNode root) {
        List<Integer> result = new ArrayList<>();

        // 边界条件检查
        if (root == null) {
            return result;
        }

        // 1. 创建队列用于存储节点
        Queue<TreeNode> queue = new LinkedList<>();

        // 2. 将根节点加入队列
        queue.offer(root);

        // 3. 当队列不为空时，循环处理
        while (!queue.isEmpty()) {
            // 4. 取出队首节点并访问
            TreeNode node = queue.poll();
            result.add(node.val);

            // 5. 将左子节点加入队列
            if (node.left != null) {
                queue.offer(node.left);
            }

            // 6. 将右子节点加入队列
            if (node.right != null) {
                queue.offer(node.right);
            }
        }

        return result;
    }

    // 测试方法
    public static void main(String[] args) {
        // 构建测试二叉树
        //       1
        //      / \
        //     2   3
        //    / \
        //   4   5

        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(5);

        BinaryTreeTraversal traversal = new BinaryTreeTraversal();

        System.out.println("前序遍历(递归): " + traversal.preorderTraversal(root));
        System.out.println("前序遍历(迭代): " + traversal.preorderTraversalIterative(root));

        System.out.println("中序遍历(递归): " + traversal.inorderTraversal(root));
        System.out.println("中序遍历(迭代): " + traversal.inorderTraversalIterative(root));

        System.out.println("后序遍历(递归): " + traversal.postorderTraversal(root));
        System.out.println("后序遍历(迭代): " + traversal.postorderTraversalIterative(root));

        System.out.println("层序遍历: " + traversal.levelOrderTraversal(root));
    }
}