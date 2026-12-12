
public class peak {
	public static void main(String[] args) {
		int[] arr = { 10,20,30};
		for(int i = 1;i<arr.length-1;i++) {
			if(arr[i]>arr[i-1]&&arr[i]>arr[i+1]) {
				System.out.println("Peak"+ arr[i]);
			}
		}
	}

}
