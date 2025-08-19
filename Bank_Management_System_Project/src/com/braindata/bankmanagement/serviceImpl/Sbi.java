package com.braindata.bankmanagement.serviceImpl;

import java.util.Scanner;
import java.util.*;
import com.braindata.bankmanagement.model.Account;
import com.braindata.bankmanagement.service.Rbi;

public class Sbi implements Rbi {

	Scanner sc=new Scanner(System.in);
	Account a=new Account();
	double amount;
	double p;
	@Override
	public void createAccount() 
	{
     System.out.println("Enter Accno");
     a.setAccNo(sc.nextInt());
     System.out.println("Enter Name");
     a.setName(sc.next());
     System.out.println("Enter MobNo");
     a.setMobNo(sc.next());
     System.out.println("Enter adharNo");
     a.setAdharNo(sc.next());
     System.out.println("Enter gender");
     a.setGender(sc.next());
     System.out.println("Enter Balance");
     a.setBalance(sc.nextDouble());
     
	}

	@Override
	public void displayAllDetails() 
	{
		System.out.println("Enter AccountNo"+a.getAccNo());
		System.out.println("Enter AccountName"+a.getName());
		System.out.println("Enter AccountMobNo"+a.getMobNo());
		System.out.println("Enter AccountAdharNo"+a.getAdharNo());
		System.out.println("Enter AccountGender"+a.getGender());
		System.out.println("Enter AccountAge"+a.getAge());
		System.out.println("Enter AccountBalance"+a.getBalance());
	}

	@Override
	public void depositeMoney() 
	{
		System.out.println("Your Current Amount"+a.getBalance());
		System.out.println("Enter Your DepositeAmount");
		double b=sc.nextDouble();
		   amount = b+a.getBalance();
		System.out.println("your updated Amount"+amount);
		
	}

	@Override
	public void withdrawal() 
	{
	System.out.println("Enter Amount for withdrawal");
	double w=sc.nextDouble();
	if(w>=amount)
	{
		System.out.println("poor amount");
	}
	else {
		double p=w-amount;
		System.out.println("your money withdrawal sussesfully");
	}
	}
	

	@Override
	public void blanceCheck() 
	{
		Random r=new Random();
		int otp=r.nextInt(1000,9999);
		System.out.println("Enter Otp for blance check"+otp);
		System.out.println("Enter receive otp");
		int receiveotp=sc.nextInt();
		if(otp==receiveotp)
		{
			System.out.println("valid otp");
			System.out.println("your Account Blance is"+p);
			}
		else {
			System.out.println("invalid otp");
		}
	}

}
