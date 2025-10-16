package org.string;

public class LitNonLi {
	public static void main(String[] args) {
		System.out.println("Literal String:");
		String a= "JAVA";
		String b= "JAVA";
		System.out.println(a+"\t"+System.identityHashCode(a));
		System.out.println(b+"\t"+System.identityHashCode(b));
		System.out.println(" ");
		
		String c= "java";
		String d= "program";
		String e= "javaprogram";
		System.out.println(c+"\t"+System.identityHashCode(c));
		System.out.println(d+"\t"+System.identityHashCode(d));
		System.out.println(e+"\t"+System.identityHashCode(e));
		System.out.println(" ");
		System.out.println("Non Literal String:");
		String f = new String ("selenium");
		String g = new String ("selenium");
		System.out.println(f+"\t"+System.identityHashCode(f));
		System.out.println(g+"\t"+System.identityHashCode(g));
		System.out.println(" ");
		
		String h = new String ("java");
		String i = new String ("program");
		String j = new String ("javaprogram");
		System.out.println(h+"\t"+System.identityHashCode(h));
		System.out.println(i+"\t"+System.identityHashCode(i));
		System.out.println(j+"\t"+System.identityHashCode(j));
	}
	
}
