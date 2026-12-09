import java.util.*;
public class sales{
	public static void main(String[] args) {
		ArrayList<Integer> sale = new ArrayList<>();
		sale.add(100);
		sale.add(200);
		sale.add(300);
		sale.add(400);
		
		System.out.println(sale);
		int sum = 0;
		int n = sale.size();
		int[] pref = new int[n];
		
		for(int i = 0 ; i <n ; i++) {
			sum+=sale.get(i);
			pref[i]=sum;
			
			
			
		}
		System.out.println(Arrays.toString(pref));

		
		
	}
}