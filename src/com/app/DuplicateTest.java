package com.app;

import java.util.Scanner;

public class DuplicateTest {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the sentence: ");
		String str=sc.nextLine();
		String arr[]=str.split(" ");
//		boolean dupFound= false;
		for(int i=0;i<arr.length;i++){
			String word= arr[i];
			boolean dup= duplicateFun(word);
			if(dup){
				System.out.println("False");
				System.out.println(word);
				return;
			}
		}
		System.out.println("True");
	}
	public static boolean duplicateFun(String word){
		char arr1[]=word.toCharArray();
		boolean found= false;
		for(int i=0;i<arr1.length;i++){
			for(int j=i+1;j<arr1.length;j++){
				if(arr1[i]==arr1[j]){
					found=true;
					return found;
				}
			}
		}
		
		return found;
	}

}
