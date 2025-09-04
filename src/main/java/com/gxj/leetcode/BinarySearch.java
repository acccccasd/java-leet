package com.gxj.leetcode;

/**
 * 二分查找算法实现
 */
public class BinarySearch {
    
    /**
     * 在有序数组中查找目标值
     * @param nums 有序数组（升序）
     * @param target 目标值
     * @return 目标值在数组中的索引，如果不存在则返回-1
     */
    public static int search(int[] nums, int target) {
        int left = 0;
        int right = nums.length - 1;
        
        while (left <= right) {
            int mid = left + (right - left) / 2;
            
            if (nums[mid] == target) {
                return mid;
            } else if (nums[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        
        return -1;
    }
    
    /**
     * 二分查找的递归实现
     * @param nums 有序数组（升序）
     * @param target 目标值
     * @param left 左边界
     * @param right 右边界
     * @return 目标值在数组中的索引，如果不存在则返回-1
     */
    public static int searchRecursive(int[] nums, int target, int left, int right) {
        if (left > right) {
            return -1;
        }
        
        int mid = left + (right - left) / 2;
        
        if (nums[mid] == target) {
            return mid;
        } else if (nums[mid] < target) {
            return searchRecursive(nums, target, mid + 1, right);
        } else {
            return searchRecursive(nums, target, left, mid - 1);
        }
    }
    
    /**
     * 递归实现的包装方法
     * @param nums 有序数组（升序）
     * @param target 目标值
     * @return 目标值在数组中的索引，如果不存在则返回-1
     */
    public static int searchRecursive(int[] nums, int target) {
        return searchRecursive(nums, target, 0, nums.length - 1);
    }
    
    /**
     * 测试方法
     */
    public static void main(String[] args) {
        int[] nums = {-1, 0, 3, 5, 9, 12};
        int target1 = 9;
        int target2 = 2;
        
        System.out.println("数组: [-1, 0, 3, 5, 9, 12]");
        System.out.println("查找 " + target1 + " 的索引: " + search(nums, target1));
        System.out.println("查找 " + target2 + " 的索引: " + search(nums, target2));
        
        System.out.println("递归实现:");
        System.out.println("查找 " + target1 + " 的索引: " + searchRecursive(nums, target1));
        System.out.println("查找 " + target2 + " 的索引: " + searchRecursive(nums, target2));
    }
}