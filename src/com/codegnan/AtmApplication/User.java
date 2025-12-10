package com.codegnan.AtmApplication;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class User
{
	Scanner sc=new Scanner (System.in);
	
	private static String URL="jdbc:mysql://localhost:3306/Atm";
	private static String Uname="root";
	private static String Password="Ganesh08p@";
	
	static String found=null;
	
	public boolean userLogin(String acno,String pin) 
	{
		boolean isval=false;
		
		try 
		{
			Connection con = DriverManager.getConnection(URL, Uname, Password);
			String query="select accno,pin from users where accno=? AND pin=?";
			PreparedStatement st=con.prepareStatement(query);
			st.setString(1, acno);
			st.setString(2, pin);
			
			ResultSet rs=st.executeQuery();
			
			while(rs.next())
			{
				isval=true;
				found=acno;
			}
			
			con.close();
			st.close();
		} 
		catch (SQLException e) 
		{
			e.printStackTrace();
		}
		
		return isval;
	}
	
	
	public void recordTransaction(String type, double amount) {
        String sql = "INSERT INTO transactions (accno, type, amount) VALUES (?, ?, ?)";
        try (Connection con = DriverManager.getConnection(URL, Uname, Password);
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, found);
            ps.setString(2, type);
            ps.setDouble(3, amount);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
	
	
	public void withDraw() throws Invalid
	{
		System.out.print("\n"+"Enter the amount to withdraw: ");
		double n=sc.nextDouble();
	
		try {
			
			Connection con = DriverManager.getConnection(URL, Uname, Password);
			String query="select balance from users where accno = ?";
			PreparedStatement st=con.prepareStatement(query);
			st.setString(1, found);
			
			ResultSet rs=st.executeQuery();
			
			if(rs.next())
			{
				double balance=rs.getDouble("balance");
				
				if(n<balance && n%100==0)
				{
					
					double bal=balance-n;
					String qr="update users set balance = ? where accno = ? ";
					PreparedStatement pst=con.prepareStatement(qr);
					pst.setDouble(1, bal);
					pst.setString(2, found);
					pst.executeUpdate();
					
					recordTransaction("Debit", n);
					
					System.out.println(ConsoleColors.GREEN + "\n"+"\n"+"-------------*** Transaction successful! ***-------------"+"\n"+"\n" + ConsoleColors.RESET);
				}
				else
				{
			        System.out.println((ConsoleColors.YELLOW + "\n"+"Insufficient Balance (or) Enter amount that multiples of hundred"+ ConsoleColors.RESET));
				}
			}
			else
			{
				throw new Invalid("Account Not Found");
			}
			con.close();
			st.close();
			
		}
		catch (SQLException e) 
		{
			e.printStackTrace();
		}
	  	
	}
	
	
	public void Deposit() throws Invalid
	{
		System.out.print("\n"+"Enter the amount to deposit: ");
		double n1=sc.nextDouble();
		
		
		try {
			
			Connection con = DriverManager.getConnection(URL, Uname, Password);
			String query="select balance from users where accno = ?";
			PreparedStatement st=con.prepareStatement(query);
			st.setString(1, found);
			
			ResultSet rs=st.executeQuery();
			
			if(rs.next())
			{
				double balance=rs.getDouble("balance");
				
				if(n1>=100)
				{
					
					double bal=balance+n1;
					String qr="update users set balance = ? where accno = ? ";
					PreparedStatement pst=con.prepareStatement(qr);
					pst.setDouble(1, bal);
					pst.setString(2, found);
					pst.executeUpdate();
					
					 recordTransaction("Credit", n1);
					
					System.out.println(ConsoleColors.GREEN + "\n"+"\n"+"-------------*** Transaction successful! ***-------------"+"\n"+"\n" + ConsoleColors.RESET);
				}
				else
				{
					throw new Invalid("Enter amount greater than 100");
				}
			}
			else
			{
				throw new Invalid("Account Not Found");
			}
			con.close();
			st.close();
			
		} 
		catch (SQLException e) 
		{
			e.printStackTrace();
		}
			
	}
	
	
	
	public void checkBalance()
	{
		try 
		{
			Connection con = DriverManager.getConnection(URL, Uname, Password);
			String query="select balance from users where accno = ?";
			PreparedStatement st=con.prepareStatement(query);
			st.setString(1, found);
			ResultSet rs=st.executeQuery();
			
			while(rs.next())
			{
				System.out.println(ConsoleColors.BLUE +"\n"+"\n"+ "Available Balance: "+"\n"+ ConsoleColors.RESET+rs.getDouble("balance"));
			}
			con.close();
			st.close();
		} 
		catch (SQLException e) 
		{
			e.printStackTrace();
		}	
		
	}
	
	
	
	public void viewTransactionHistory() {
        String sql = "SELECT * FROM transactions WHERE accno = ?";

        try (Connection con = DriverManager.getConnection(URL, Uname, Password);
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, found);
            ResultSet rs = ps.executeQuery();

            System.out.println("\n========== Transaction History =========="+"\n");
            while (rs.next()) {
            	System.out.println("AccountNo :"+rs.getString("accno"));
                System.out.println("Type      : " + rs.getString("type"));
                System.out.println("Amount    : " + rs.getDouble("amount"));
                System.out.println("----------------------------------------");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
	
	
	
	
	
	public void userOperations() throws Exception
	{
			System.out.print("\n"+"Enter Account number: ");
			String acno=sc.next();
			System.out.print("\n"+"Enter Pin: ");
			String pin=sc.next();
			System.out.println();
			
			boolean found=userLogin(acno,pin);
			
			if(!found)
			{
				throw new Exception("-----------*** No User Found ***-----------"+"\n");
			}
	        	System.out.println(ConsoleColors.BLUE +"\n"+"-----------*** User Login Successfull! ***-----------"+"\n"+ ConsoleColors.RESET);
				boolean value=true;
				while(value)
				{
					System.out.println();
					System.out.println("1) Withdraw Money    [1]"+"\n2) Deposit Money     [2]"+"\n3) Check Balance     [3]"+"\n4) View Transactions [4]"+"\n5) Exit              [5]");
					System.out.println();
					System.out.print("Choose the above Options and select a number to process operations: ");
					int n=sc.nextInt();
					
					switch(n)
					{
						case 1:
							try 
							{
								withDraw();
							}
							catch(Invalid e)
							{
								e.printStackTrace();
							}
							break;
						case 2:
							try 
							{
								Deposit();	
							}
							catch(Invalid e)
							{
								e.printStackTrace();
							}
							break;
						case 3:
							checkBalance();
							break;
						case 4:
							viewTransactionHistory();
							break;
						case 5:
							value=false;
							System.out.println(ConsoleColors.GREEN + "\n"+"\n"+"--------------*** Exited From User! ***---------------"+"\n"+"\n" + ConsoleColors.RESET);
							break;
						default:
					        System.out.println(ConsoleColors.YELLOW + "\n"+"---------------*** Warning: Invalid input! ***-----------------" + ConsoleColors.RESET);
							break;
					}
				}
	}

}
