package com.codegnan.AtmApplication;

import java.util.*;

public class Account 
{
	private String Username;
	private String Location;
	private String AccountNumber;
	private String Pin;
	private double Balance;
	Scanner sc=new Scanner(System.in);
	
	public Account(String Username, String Location, String AccountNumber, String Pin, double Balance)
	{
		this.Username=Username;
		this.Location=Location;
		this.AccountNumber=AccountNumber;
		this.Pin=Pin;
		setBalance(Balance);
	}
	
	
	public String getUsername()
	{
		return Username;
	}
	public String getLocation()
	{
		return Location;
	}
	public String getAccountNumber()
	{
		return AccountNumber;
	}
	public String getPin()
	{
		return Pin;		
	}
	public double getBalance()
	{
		return Balance;
	}
	
	
	public void setBalance(double Balance)
	{
		if(Balance>=0)
		{
			this.Balance=Balance;
		}
		else
		{
			System.out.println("Amount should be greater than 100");
			System.out.println("Enter valid amount: ");
			double bl=sc.nextDouble();
			setBalance(bl);
		}
	}
	
	
	
	public String toString()
	{
		return "username: "+Username+"\nlocation: "+Location+"\naccno: "+AccountNumber+"\npin: "+Pin +"\nBalance "+ Balance;
	}
	
}
