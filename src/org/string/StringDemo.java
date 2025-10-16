package org.string;

public class StringDemo {
public static void main(String[] args) {
	         //01234567890123456789012345678
	String a= "Computer programming language";
	int length = a.length();                                   //a.length;(ctrl+2+l) //1
	System.out.println("Length of the  given String="+length); //overall count of the letter
	System.out.println("Index of the given String="+(length-1)); //index=(length-1) 
	char charAt = a.charAt(9);                              //a.chartAt;(c2l)       //2
	System.out.println("Character of String in 9th place="+charAt);
	int indexOf = a.indexOf("m");                         //a.indexOd;(c2l)        //3
	System.out.println("Starting index="+indexOf);       //from start m is 2nd place
	int lastIndexOf = a.lastIndexOf("m");               //a.lastIndexOf;(c2l)        //4
	System.out.println("Last Index="+lastIndexOf);     //from last m is in 16th place
	String upperCase = a.toUpperCase();                                              //5
	System.out.println("Upper Case="+upperCase);
	String lowerCase = a.toLowerCase();                                              //6
	System.out.println("Lower Case="+lowerCase);
	boolean empty = a.isEmpty();                                                    //7
	System.out.println("Page is Empty="+empty);
boolean contains = a.contains("ing");                                              //8
System.out.println("String a Contains ing="+contains);
boolean startsWith = a.startsWith("pro");                                         //9
System.out.println("String StartWith Pro="+startsWith);
boolean endsWith = a.endsWith("age");                                            //10
System.out.println("String endstWith age="+endsWith);
String replace = a.replace('m', '3');                                          //11
System.out.println("Replace m into 3="+replace);
String replaceAll = a.replaceAll("language", "1234567");                     //12
System.out.println("Replace All language into ="+replaceAll);
String startingIndex = a.substring(9);                                     //13
System.out.println("String Starts from 9th place="+startingIndex); 
String startAndEndIndex = a.substring(9, 20);                             //14
System.out.println("Sring start from 9th pl and end in 19th place="+startAndEndIndex);
}
}
