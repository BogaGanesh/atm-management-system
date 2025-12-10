package com.codegnan.AtmApplication;

import java.util.Random;

public class RandomDemo {

	public static void main(String[] args) {

		Random rm=new Random();
		String str="SBI";
		
		for(int i=0; i<=10; i++)
		{
			int num=rm.nextInt(10);
			str=str+num;
		}
		System.out.println(str);
	}

}
