package com.codegnan.controlstatements;

import java.util.Scanner;

public class wishes {

	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter your City name");
		String city=scanner.next();
		if(city.equalsIgnoreCase("Hyderabad")) {
			System.out.println("Hello Hyderabadi...Adab");
		}else {
			if(city.equalsIgnoreCase("Banglore")) {
				System.out.println("Hello Kannada...Namaskara");
			}else {
				if(city.equalsIgnoreCase("Chennai")) {
					System.out.println("Hello Madrasi...Vanakkam");
				}else {
					System.out.println("Please Enter valid city name");
				}
			}
		}
scanner.close();
	}

}
