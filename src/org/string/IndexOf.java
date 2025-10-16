package org.string;

public class IndexOf {
	public static void main(String[] args) {
		String a= "welcometojava";
		int lastIndexOf = a.lastIndexOf("e");
		System.out.println("Last Index Of e="+lastIndexOf);
		String b ="seleniumAutomationTool";
		int indexOf = b.indexOf("m");
		System.out.println("Index of m="+indexOf);
		String c = "theatre";
		int indexOf2 = c.indexOf("t");
		System.out.println("Index of t="+indexOf2);
		String d = "j a v a p r o g r a m ";
		int lastIndexOf2 = d.lastIndexOf("emptyspace");
		System.out.println(lastIndexOf2);
		String e="9876543210";
		int indexOf3 = e.indexOf("8");
		System.out.println(indexOf3);
	}

}
