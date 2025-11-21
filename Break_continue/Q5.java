package com.Break_continue;

public class Q5 {
	public static void main(String[] args) {
		// Print the table of 12, but stop when the product becomes 60.
		for(int i = 1; i<= 10; i++) {
			int product = 12*i;
			if(product == 60 ) {
				break;
				
			}
			System.out.println(product);
		}
	}

}
