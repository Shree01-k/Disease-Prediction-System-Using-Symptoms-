package org.techhub.clientApp;

import java.util.Scanner;

import org.techhub.Model.AdminLogin;
import org.techhub.repository.ValidateAdmin;
import org.techhub.repository.ValidateAdminRepoImpl;

public class ClientApplication {

	public static void main(String[] args) {
		
		 String name;
		 String password;
		
		do {
			 Scanner sc=new Scanner(System.in);
			 System.out.println("Enter 1 : for Admin Login");
			 System.out.println("Enter 2: for User Login");
			 
			 int ch=sc.nextInt();
			 switch(ch) {
               
			 case 1:
				 System.out.println("Enter the Admin name");
				 name=sc.nextLine();
				 
				 System.out.println("Enter the Admin Passwd");
				 password=sc.nextLine();
				 
				 AdminLogin login=new AdminLogin();
				 login.setUsername(name);
				 login.setPassword(password);
				 
				 // here we create validate admin reference and object of validateadminrepo  for validation purpose
				 ValidateAdmin validateAdmin=new ValidateAdminRepoImpl();
				 
				 // checks login will pass or fail
				 boolean b=validateAdmin.verifyAdminLogin(login);
				 
				 if(b) {
					 
					 System.out.println(" Admin Login Successful..................");
				 }
				 else {
					 
					 System.out.println("Admin  login Failed.......................");
				 }
				 
			 }
			 
			
		}while(true);

	}

}
