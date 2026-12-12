///Find the maximum sum of a continuous subarray using two for loops.


//Opposite-direction pointers
public class sliding{
    public static void main(String[] args) {
        int[] arr = {2, 4, 6, 8, 10};
        int target = 16;
        int left = 0;
        int right = arr.length - 1;
        
        while (left < right) {
            int sum = arr[left] + arr[right];
            if (sum == target) {
                System.out.println(arr[left] + " " + arr[right]);
                break;
            }
            else if (sum < target) {
                left++;
            }
            else {
                right--;
            }
        }
    }
}