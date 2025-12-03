package org.techhub.repository;

import org.techhub.Model.AdminLogin;
import org.techhub.dbConfig.DBInitilize;

public class ValidateAdminRepoImpl extends DBInitilize implements ValidateAdminRepo {

	@Override
	public boolean verifyAdminLogin(AdminLogin login) {

		try {
			
			pstmt = conn.prepareStatement("SELECT * FROM admin WHERE name=? AND password=?");

			pstmt.setString(1, login.getUsername());
			pstmt.setString(2, login.getPassword());

			rs = pstmt.executeQuery();

			return rs.next(); 
		} catch (Exception ex) {
			System.out.println("Exception in AdminValidateRepoImpl");
			ex.printStackTrace();
		}

		return false;
	}
}
