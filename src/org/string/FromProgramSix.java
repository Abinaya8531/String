package org.string;

public class FromProgramSix {
public static void main(String[] args) {
	String a= "Welcome to class java";
	String replaceAll2 = a.replaceAll("java", "python");
	System.out.println(replaceAll2);
String b= "SoftwareTesting";
String replaceAll = b.replaceAll("SoftwareTesting", "Automation Testing");
System.out.println(replaceAll);
String c= "Welcome to class java";
String replace = c.replace(' ', '#');
System.out.println(replace);
String d= "Testingtool24@gmail.com";
String replaceAll3 = d.replaceAll("gmail", "yahoo");
System.out.println(replaceAll3);
String e= "3-53-2m,Balamurugan,Thanjavur, pincode-605001";
String replaceAll4 = e.replaceAll(", pincode-605001", ". ");
System.out.println(replaceAll4);
String f= "Selenium";
String lowerCase = f.toLowerCase();
System.out.println(lowerCase);
String g = "javaprogram";
String upperCase = g.toUpperCase();
System.out.println(upperCase);
String h= "Welcome to class java";
boolean startsWith = h.startsWith("Welcome");
System.out.println("Starts With Welcome="+startsWith);
String i= "Welcome to class java";
boolean endsWith = i.endsWith("java");
System.out.println("end With java="+endsWith);
String j= "Welcome to class java";
boolean endsWith2 = j.endsWith("class");
System.out.println("end With class="+endsWith);
String k= "Welcome to class java";
boolean empty = k.isEmpty();
System.out.println("empty or not="+empty);
String l= " ";
boolean empty2 = l.isEmpty();
System.out.println("is empty or not="+empty2);
 }
}
