class Solution {
    public boolean searchMatrix(int[][] a, int target) {
        int low = 0;
        int high = a.length - 1;
        int row = -1;
        while (low <= high) {
            int mid = (low + high) / 2;
            if (a[mid][0] <= target) {
                row = mid;
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        if (row == -1)
            return false;

        low = 0;
        high = a[0].length - 1;
        while (low <= high) {
            int mid = (low + high) / 2;
            if (a[row][mid] == target) {
                return true;
            } else if (a[row][mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return false;
    }
}