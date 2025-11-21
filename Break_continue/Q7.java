package com.Break_continue;

public class Q7 {
	public static void main(String[] args) {
		// Print numbers from 1 to 100 but skip numbers ending with digit 5.
		for (int i = 1; i <= 100; i++) {
			if (i % 10 == 5) {
				continue; // skips 5
			}
			System.out.println(i);
		}
	}

}
