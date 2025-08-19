package com.braindata.bankmanagement.client;

import java.util.Scanner;

import com.braindata.bankmanagement.serviceImpl.Sbi;

public class Test 
{
public static void main(String[]args)
{
	Sbi s=new Sbi();
//	s.createAccount();
//	s.displayAllDetails();
//	s.depositeMoney();
//	s.withdrawal();
//	s.blanceCheck();
	
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter your choice\n 1.createAccount\n 2.displayAllDetails\n 3.depositeMoney\n 4.withdrawal\n 5.blanceCheck");
	int num=sc.nextInt();
	switch(num)
	{
	case 1:
		s.createAccount();
		break;
		case 2:
		s.displayAllDetails();
		break;
	case 3:
		s.depositeMoney();
		break;
	case 4:
		s.withdrawal();
		break;
	case 5:
		s.blanceCheck();
		break;
		
	}
}
}
