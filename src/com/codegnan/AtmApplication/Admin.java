package com.codegnan.AtmApplication;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;
import java.util.Random;

public class Admin 
{
	
	private static String URL="jdbc:mysql://localhost:3306/Atm";
	private static String Uname="root";
	private static String Password="Ganesh08p@";
	
	
	static int admin_pin=1234;
	
	static int count=0;
	Scanner sc=new Scanner(System.in);
	Random rm=new Random();
	
	
	
	public void AccountCreation()
	{
		System.out.println(" ");
		System.out.print("Enter Username: ");
		String username =sc.next();
		System.out.print("Enter location: ");
		String location=sc.next();
		System.out.print("Create pin: ");
		String pin =sc.next();
		System.out.print("Enter Amount to Deposit: ");
		double balance=sc.nextDouble();
		String accno="SBI100";
		for(int i=0; i<=10; i++)
		{
			int num=rm.nextInt(10);
			accno=accno+num;
		}
		
		try {
			
			Connection con=DriverManager.getConnection(URL, Uname, Password);
			String query="insert into users(username, location, accno, pin, balance) values(?, ?, ?, ?, ?)";
			PreparedStatement st=con.prepareStatement(query);
			
			st.setString(1, username);
			st.setString(2, location);
			st.setString(3, accno);
			st.setString(4, pin);
			st.setDouble(5, balance);
			
			st.executeUpdate();
			
			
			con.close();
			st.close();
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
	
	}
	
	
	
	public void viewAllAccount() throws Invalid, ClassNotFoundException
	{
		System.out.println(" ");
		boolean val=false;
			
			try {
				Class.forName("com.mysql.cj.jdbc.Driver");
				Connection con = DriverManager.getConnection(URL, Uname, Password);
				String query="select * from users";
				PreparedStatement st=con.prepareStatement(query);
				
				ResultSet rs=st.executeQuery();
				
				while(rs.next())
				{
					val=true;
					System.out.println("Username: "+rs.getString(1));
					System.out.println("Location: "+rs.getString(2));
					System.out.println("Account No: "+rs.getString(3));
					System.out.println("Pin Number: "+rs.getString(4));
					System.out.println("Amount: "+rs.getDouble(5));
					System.out.println("-------------------------------");
				}
				
				if(!val)
				{
			        System.out.println((ConsoleColors.YELLOW + "\n"+"---------------*** No Accounts Found! ***-----------------"+"\n"+ ConsoleColors.RESET));
				}
				else
				{
					System.out.println(ConsoleColors.GREEN + "\n"+"\n"+"--------------*** Displayed All Accounts! ***---------------"+"\n"+"\n" + ConsoleColors.RESET);
				}
				
				con.close();
				st.close();
				
			} catch (SQLException e) {
				e.printStackTrace();
			}
		
	}
	
	
	public void deleteAccount() throws Invalid
	{
		
		boolean val=true;
		
		try {
			Connection con = DriverManager.getConnection(URL, Uname, Password);
			String qr="select count(*) as total from users";
			PreparedStatement pst=con.prepareStatement(qr);
			ResultSet rs=pst.executeQuery();
			
			if (rs.next()) 
			{
	            int total = rs.getInt("total");
	            if (total > 0) 
	            {
	                val = false;
	            }
	        }
		} 
		catch (SQLException e) 
		{
			e.printStackTrace();
		}
		
		if(!val)
		{
			System.out.print("\n"+"Enter a Account number: ");
			String str=sc.next();
			
			try 
			{
				Connection conn = DriverManager.getConnection(URL, Uname, Password);
				String query="delete from users where accno=?";
				PreparedStatement st=conn.prepareStatement(query);
				st.setString(1, str);
				int rows=st.executeUpdate();
				
				
				if(rows==0)
				{
					System.out.println();
			        throw new Invalid(ConsoleColors.YELLOW +"No Accounts Found!"+ ConsoleColors.RESET);
				}
				else
				{
					System.out.println(ConsoleColors.GREEN + "\n"+"\n"+"--------------*** Account Successfully Deleted ***---------------"+"\n"+"\n" + ConsoleColors.RESET);
				}
				
				conn.close();
				st.close();
				
			} 
			catch (SQLException e) 
			{
				e.printStackTrace();
			}
			
		}
		else
		{
			System.out.println("\n"+ConsoleColors.YELLOW +"-------------*** No Accounts Found! --------------***"+ ConsoleColors.RESET+"\n");
		}
			
	}
		
	
	
	public void Admin_operations()
	{
		
                int j=3;
                while(j>0) 
                {
	                System.out.print("\n"+"Enter admin pin: ");
	  				int a=sc.nextInt();
					boolean value=true;
					System.out.println();
					
				if(admin_pin==a)
				{   j=0;
		        	System.out.println(ConsoleColors.BLUE +"\n"+"-----------*** Admin Login Successfull! ***-----------"+"\n"+ ConsoleColors.RESET);
					System.out.println( );
					while(value)
					{
						System.out.println("1) Create Account   [1]");
						System.out.println("2) View Account     [2]");
						System.out.println("3) Delete Account   [3]");
						System.out.println("4) Exit             [4]");
						System.out.print("\n"+"Choose the above Options and select a number to process operations: ");
						int b=sc.nextInt();
						switch(b)
						{
						case 1:
							System.out.println();
							System.out.print("Enter the number of accounts to be created: ");
							int rep=sc.nextInt();
							for(int i=0; i<rep; i++)
							{
							AccountCreation();
							System.out.println(ConsoleColors.GREEN + "\n"+"\n"+"--------------*** Account Created Successfully! ***---------------"+"\n"+"\n" + ConsoleColors.RESET);
							}
							break;
						case 2:
							try
							{
								viewAllAccount();
							}
							catch(Exception e)
							{
								e.printStackTrace();
							}
							break;
						case 3:
							try
							{
							deleteAccount();
							}
							catch(Invalid e)
							{
								e.printStackTrace();
							}
							break;
						case 4:
							value=false;
							System.out.println(ConsoleColors.GREEN + "\n"+"\n"+"--------------*** Exited From Admin! ***---------------"+"\n"+"\n" + ConsoleColors.RESET);
							break;
						default:
					        System.out.println(ConsoleColors.YELLOW + "\n"+"---------------*** Warning: Invalid input! ***-----------------" + ConsoleColors.RESET);
							break;
						}
					}
					
				}
				else if(j>1)
				{
					System.out.println("\n"+"Incorrect pin you have only"+" "+(j-1)+" "+"chances"+"\n");
					j--;
				}
				else 
				{
			        System.out.println(ConsoleColors.YELLOW + "\n"+"---------------*** Please try again after some time! ***-----------------"+ ConsoleColors.RESET);
					j=0;
				}
				
		}
				
		
	}
}
