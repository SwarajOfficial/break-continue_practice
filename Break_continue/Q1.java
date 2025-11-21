package com.Break_continue;

public class Q1 {
	public static void main(String[] args) {
		// Print numbers from 1 to 50 but stop when number becomes 25
		for (int i = 1; i <= 50; i++) {
			if (i == 26) {
				break;
			}
			System.out.println(i);
		}
	}

}
