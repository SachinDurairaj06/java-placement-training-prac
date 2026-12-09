// variable method constructor block
import java.util.Scanner;

public class Demo{
	public void add() {
		int a = 10;
		int b = 11; 
		int c = a + b;
		System.out.println(c);
	}
	public void sub() {
		int a = 5 ;
		int b = 3;
		int c = a-b;
		System.out.println(c);
	}
	public void div() {
		int a = 4;
		int b = 2 ;
		int c = a/b;
		System.out.println(c);

	}
	public void mul() {
		int a = 4;
		int b =2 ;
		int c = a * b;
		System.out.println(c);

		
	}
	void m1()
	{
		System.out.println("Welcome to CalC");
	}
	public void fib() {
		int sum = 0;
		for(int i = 1 ; i <= 7 ; i++ ) {
			sum+=i;
		}
		System.out.println(sum);

	}
	public void fac() {
		int sum = 1;
		for(int i = 1 ; i <= 7 ; i++) {
			sum *= i;
		}
		System.out.println(sum);

	}
	
public static void main(String[] args) {
	Demo srm = new Demo();
	srm.m1();
	srm.add();
	srm.sub();
	srm.mul();
	srm.div();
	srm.fac();
	srm.fib();
	
}
}