package com.uddhav;

public class ImmutableString {
	
	String name = "Uddhav";
	public void print() {
		System.out.println(name);
		System.out.println(name.concat(" " + "Bhople"));
	}
	public static void main(String[] args) {
		
		ImmutableString obj = new ImmutableString();
		obj.print();
		

	}

}
