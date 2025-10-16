package org.string;

public class EqualsEqualsIgnore {
public static void main(String[] args) {
	String a= "Java";
	String b= "Java";
	boolean equals = a.equals(b);
	String c= "Java";
	String d= "java";
	boolean equals2 = c.equals(d);
	String e= "Social media";
	String f= "SocialMedia";
	boolean equals3 = e.equals(f);
	String g= "Java";
	String h= "java";
	boolean equalsIgnoreCase = g.equalsIgnoreCase(h);
	String i= "SeleniumTool";
	String j= "seleniumtool";
	boolean equalsIgnoreCase2 = i.equalsIgnoreCase(j);
	System.out.println("Equals EqualsIgnoreCase Concept");
	System.out.println(equals);
	System.out.println(equals2);
	System.out.println(equals3);
	System.out.println(equalsIgnoreCase);
	System.out.println(equalsIgnoreCase2);
}
}
