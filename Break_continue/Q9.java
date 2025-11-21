package com.Break_continue;

public class Q9 {
	public static void main(String[] args) {
		//Print numbers from 10 to 100 but skip numbers between 40 and 50.
		for(int i = 10; i<=100; i++) {
			if (i >=40 && i <=50) {
				continue;
				
			}
			
			System.out.println(i);
		}
	}

}
