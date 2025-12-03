package org.techhub.clientApp;

import java.util.Scanner;
import org.techhub.Model.AdminLogin;
import org.techhub.Model.SymptomsModel;
import org.techhub.Model.User;
import org.techhub.repository.ValidateAdminRepoImpl;
import org.techhub.repository.DiseasesRepoImpl;
import org.techhub.repository.SymptomsRepoImpl;
import org.techhub.repository.UserRepoImpl;

public class ClientApplication {

	public static void main(String[] args) {
		ValidateAdminRepoImpl adminRepo = new ValidateAdminRepoImpl();
		UserRepoImpl userRepo = new UserRepoImpl();
		SymptomsRepoImpl symptomRepo = new SymptomsRepoImpl();
		DiseasesRepoImpl diseasesRepo = new DiseasesRepoImpl();
		Scanner sc = new Scanner(System.in);

		while (true) {
			System.out.println("Enter 1 : for Admin Login");
			System.out.println("Enter 2 : for User Login");
			int ch = sc.nextInt();
			sc.nextLine();

			switch (ch) {
			case 1:
				System.out.println("Enter Admin name:");
				String name = sc.nextLine();
				System.out.println("Enter Admin password:");
				String password = sc.nextLine();

				AdminLogin login = new AdminLogin(name, password);
				if (adminRepo.verifyAdminLogin(login)) {
					System.out.println("Admin Login Successful!");
					// Admin can manage users & symptoms here
					adminMainMenu(userRepo, symptomRepo,diseasesRepo, sc);
				} else {
					System.out.println("Admin Login Failed!");
				}
				break;

			case 2:
				System.out.println("Enter Username:");
				String uname = sc.nextLine();
				System.out.println("Enter Password:");
				String upass = sc.nextLine();

				User user = new User(0, uname, upass);
				if (userRepo.verifyUserLogin(user)) {
					System.out.println("User Login Successful!");
					manageDiseases(diseasesRepo,sc);
					
				} else {
					System.out.println("User Login Failed!");
				}
				break;
			}
		}
	}

	// ---- Admin Main Menu ------
	private static void adminMainMenu(UserRepoImpl userRepo, SymptomsRepoImpl symptomRepo, DiseasesRepoImpl diseasesRepo,Scanner sc) {
		while (true) {
			System.out.println("------Admin Main Menu ---------------");
			System.out.println("1. Manage Users");
			System.out.println("2. Manage Symptoms");
			System.out.println("3. Manage Diseases");
			System.out.println("4. Exit");
			int choice = sc.nextInt(); 
			sc.nextLine();

			switch (choice) {
			case 1:
				manageUsers(userRepo, sc);
				break;
			case 2:
				manageSymptoms(symptomRepo, sc);
				break;
			case 3:
				manageDiseases(diseasesRepo,sc);
				break;
			case 4:
				return;
			}
		}
	}

	// ------ Manage Users -----
	private static void manageUsers(UserRepoImpl userRepo, Scanner sc) {
		while (true) {
			System.out.println("-------------- Manage Users-----------");
			System.out.println("1. Add User");
			System.out.println("2. View All Users");
			System.out.println("3. Update User");
			System.out.println("4. Delete User");
			System.out.println("5. Back to Admin Menu");
			int choice = sc.nextInt();
			sc.nextLine();

			switch (choice) {
			case 1:
				System.out.println("Enter Username:");
				String uname = sc.nextLine();
				System.out.println("Enter Password:");
				String upass = sc.nextLine();
				userRepo.addUser(new User(0, uname, upass));
				break;

			case 2:
				userRepo.viewAllUsers()
						.forEach(u -> System.out.println(u.getUid() + " " + u.getUsername() + " " + u.getPassword()));
				break;

			case 3:
				System.out.println("Enter User ID to update:");
				int uid = sc.nextInt();
				sc.nextLine();
				System.out.println("Enter new Username:");
				String newName = sc.nextLine();
				System.out.println("Enter new Password:");
				String newPass = sc.nextLine();
				userRepo.updateUser(new User(uid, newName, newPass));
				break;

			case 4:
				System.out.println("Enter User ID to delete:");
				int delId = sc.nextInt();
				sc.nextLine();
				userRepo.deleteUser(delId);
				break;

			case 5:
				return;
			}
		}
	}

	// ------Manage Symptoms ---------
	private static void manageSymptoms(SymptomsRepoImpl symptomRepo, Scanner sc) {
		while (true) {
			System.out.println("------ Manage Symptoms-------");
			System.out.println("1. Add Symptom");
			System.out.println("2. View All Symptoms");
			System.out.println("3. Update Symptom");
			System.out.println("4. Delete Symptom");
			System.out.println("5. Back to Admin Menu");
			int choice = sc.nextInt();
			sc.nextLine();

			switch (choice) {
			case 1:
				System.out.println("Enter Symptom:");
				String symptom = sc.nextLine();
				if (symptomRepo.Addsymptom(new SymptomsModel(0, symptom)))
					System.out.println("Symptom Added!");
				else
					System.out.println("Failed!");
				break;

			case 2:
				symptomRepo.viewAllSymptom().forEach(s -> System.out.println(s.getSid() + " " + s.getSymptom()));
				break;

			case 3:
				System.out.println("Enter Symptom ID to update:");
				int sid = sc.nextInt();
				sc.nextLine();
				System.out.println("Enter new Symptom Name:");
				String newSym = sc.nextLine();
				if (symptomRepo.updateSymptomsModel(new SymptomsModel(sid, newSym)))
					System.out.println("Updated Successfully!");
				else
					System.out.println("Update Failed!");
				break;

			case 4:
				System.out.println("Enter Symptom ID to delete:");
				int delid = sc.nextInt();
				sc.nextLine();
				if (symptomRepo.deleteSymptomsModel(delid))
					System.out.println("Deleted Successfully");
				else
					System.out.println("Delete Failed");
				break;  

			case 5:
				return;
			}
		}
	}
	
	private static void manageDiseases(DiseasesRepoImpl diseasesRepo,Scanner sc) {
		while(true) {
			
			System.out.println("------Manage------- ");
			System.out.println();
		}
	}

}