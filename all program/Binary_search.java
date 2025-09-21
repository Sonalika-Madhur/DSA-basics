public class Binary_search {
    // Binary search function that returns index of target
    public static int binarySearch(int[] arr, int target) {
        int str = 0, end = arr.length - 1;

        while (str <= end) {
            int mid = (str + end) / 2;

            if (target > arr[mid]) {
                str = mid + 1; // search right half
            } else if (target < arr[mid]) {
                end = mid - 1; // search left half
            } else {
                return mid; // return index
            }
        }
        return -1; // not found
    }

    public static void main(String[] args) {
        int[] arr = { -1, 2, 5, 6, 8, 9, 12 };
        int target = 8;

        int index = binarySearch(arr, target);
        System.out.println("Target found at index: " + index);
    }
}
