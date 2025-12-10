package com.codegnan.AtmApplication;

import java.util.*;

public class Atm_operations 
{
	static Scanner sc=new Scanner(System.in);
	
	// ANSI color codes
    public static final String RESET = "\u001B[0m";
    public static final String RED = "\u001B[31m";
    public static final String GREEN = "\u001B[32m";
    public static final String YELLOW = "\u001B[33m";
    public static final String BLUE = "\u001B[34m";

	public static void main(String[] args)
	{
		Admin ad=new Admin();
		User us=new User();
		
        System.out.println(ConsoleColors.BLUE +"\n"+"-----------*** Welcome to the ATM System! ***-----------"+"\n"+ ConsoleColors.RESET);
		
		boolean value=true;
		while(value)
		{
			System.out.println("1) Admin Login      [1] "+"\n2) User Login       [2] "+"\n3) Exit             [3] ");
			System.out.print("\n"+"Enter a number to Login or Exit: ");
			
			int n=sc.nextInt();
			switch(n)
			{
				case 1:
					ad.Admin_operations();
					break;
				case 2:
					try 
					{
						us.userOperations();
					}
					catch(Exception e)
					{
						System.out.println(ConsoleColors.RED + e.getMessage() + ConsoleColors.RESET);
					}
					break;
				case 3:
					value=false;
			        System.out.println(ConsoleColors.BLUE +"\n"+"\n"+"-----------*** Exited From ATM System! ***-----------"+"\n"+"\n"+ ConsoleColors.RESET);
			        System.out.println(ConsoleColors.BLUE +"\n"+"-----------*** Thank You! ***-----------"+"\n"+"\n"+ ConsoleColors.RESET);
					break;
				default:
			        System.out.println(ConsoleColors.YELLOW + "\n"+"---------------*** Warning: Invalid input! ***-----------------"+"\n" + ConsoleColors.RESET);
					break;
			}
			
		}

	}

}
