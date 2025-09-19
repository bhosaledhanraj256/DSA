public class FindMinimum {
    public static void Finding(int arr[]) {
        if (arr.length == 0) {
            System.out.println("Array is empty.");
            return;
        }

        int ans = arr[0]; // start with first element
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < ans) {
                ans = arr[i]; // update minimum
            }
        }
        System.out.println("Smallest number in the array is: " + ans);
    }

    public static void main(String[] args) {
        int arr[] = {4, 5, 7, 3, 11, 56, 1, 88};
        Finding(arr);
    }
}
