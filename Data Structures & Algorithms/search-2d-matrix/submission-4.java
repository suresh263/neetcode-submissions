/*
Binary Search
Space Complexity: O(1)
Time Complexity: O(n) -> worst case,O(1) -> best case
*/
class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        for (int row = 0; row < matrix.length; row++) {
            if (matrix[row][0] <= target && matrix[row][matrix[row].length-1] >= target) {
                return performBinarySearch(matrix[row], target);
            };
        }
        return false;
    }

    private boolean performBinarySearch(int[] arr, int target) {
        int low = 0;
        int high = arr.length - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (arr[mid] == target)
                return true;
            else if (arr[mid] > target)
                high = mid - 1;
            else
                low = mid + 1;
        }
        return false;
    }
}
