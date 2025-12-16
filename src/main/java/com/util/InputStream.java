package com.util;

import java.util.Scanner;

public class InputStream {
	public static Scanner sc = new Scanner(System.in);
	
	public static String getString(String str) {
		System.out.print(str+": ");
		String s = sc.nextLine();
		return s;
	}
	
	public static Integer getInteger(String str) {
		System.out.print(str+": ");
		Integer s = sc.nextInt();
		sc.nextLine();
		return s;
	}
	
	public static Double getDouble(String str) {
		System.out.print(str+": ");
		Double s = sc.nextDouble();
		sc.nextLine();
		return s;
	}
	
	public static boolean getBoolean(String str) {
		System.out.print(str+": ");
		boolean b =sc.nextBoolean();
		sc.nextLine();
		return b;
	}
}
