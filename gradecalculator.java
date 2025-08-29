package com.codegnan.controlstatements;

import java.util.Scanner;

public class gradecalculator {

	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter Marks");
		int Marks=scanner.nextInt();
		if(Marks>=90) {
			System.out.println("Grade : O");
		}else {
			if(Marks>=80) {
				System.out.println("Grade : s");
			}else {
				if(Marks>=70) {
					System.out.println("Grade : A");
				}else {
					if(Marks>=60) {
						System.out.println("Grade : B");
					}else {
						if(Marks>=50) {
							System.out.println("Grade : C");
						}else {
							if(Marks<35) {
								System.out.println("Grade : F");
							}
						}
					}
				}
			}
		}
scanner.close();
	}

}
