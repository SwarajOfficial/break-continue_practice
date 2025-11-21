package com.Break_continue;

public class Q10 {
	public static void main(String[] args) {
		//Print table of 12 but skip the multiples of 36.
		for (int i = 1; i<= 10; i++) {
			int num = 12*i;
			if(num%36==0) {
				continue;
			}
			System.out.println(num);
		}
	}

}
