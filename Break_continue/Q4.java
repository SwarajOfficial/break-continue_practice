package com.Break_continue;

public class Q4 {
	public static void main(String[] args) {
	//	Print numbers from 100 down to 1, but stop when the number becomes 73.
		for(int i = 100; i>=1; i--) {
			if(i==73) {
				break;
			}
			System.out.println(i);
		}
	}

}
