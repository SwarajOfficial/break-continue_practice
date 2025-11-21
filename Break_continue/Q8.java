package com.Break_continue;

public class Q8 {
	public static void main(String[] args) {
		//Print characters from ‘A’ to ‘Z’ but skip vowels.
		
		for(char chh = 'A'; chh <= 'Z'; chh++) {
			if(chh == 'A' || chh == 'E' || chh == 'I' || chh == 'O' || chh == 'U') {
				continue;
				
			}
			System.out.println(chh);
		}
	}

}
