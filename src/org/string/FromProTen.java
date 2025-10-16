package org.string;

public class FromProTen {
	public static void main(String[] args) {
		String a= "programming";
		String b= "programming";
		int compareTo = a.compareTo(b);
		System.out.println(compareTo);
		String c= "programming";
		String d= "Programming";
		int compareTo2 = c.compareTo(d);
		System.out.println(compareTo2);
		System.out.println(" ");
		
		System.out.println("Array:");
		String e="Welcome to java class";
		String[] split = e.split(" ");
		for(String s:split) {
			System.out.println(s);
		}
		System.out.println(" ");
		String f="Welcome to java class";
		String[] split2 = f.split("l");
		for(String s:split2) {
		System.out.println(s);	
		}
		System.out.println(" ");
		String g="Welcome to java class";
		String substring = g.substring(0, 7);
		System.out.println("Substring"+substring);
	}
}
