package org.string;

public class StringAllCharacters {
	public static void main(String[] args) {
		String a= "software643@gmail.com";
		boolean contains = a.contains("@");
		System.out.println("Valid Email ID="+contains);
	String b= "3-53-2m,Balamurugan,Thanjavur";
	boolean contains2 = b.contains("pincode");
	System.out.println("Invalid address="+contains2);
	String c= "automation24@gmail.com";
	boolean contains3 = c.contains("@");
	System.out.println(contains3);
	String e= "9a654e2i0";
	boolean contains4 = e.contains("965420");
	System.out.println(contains4);
	
	}

}
