package org.techhub.repository;

import org.techhub.Model.AdminLogin;
import org.techhub.dbConfig.DBInitilize;

public class ValidateAdminRepoImpl extends DBInitilize implements ValidateAdmin {

	@Override
	public boolean verifyAdminLogin(AdminLogin Login) {
		// TODO Auto-generated method stub
		
		try {
			pstmt = conn.prepareStatement("select *from admin where name=? and password=?");
			pstmt.setString(1,Login.getUsername());
			pstmt.setString(2,Login.getPassword());
			
			rs=pstmt.executeQuery();
			
			if(rs.next())
			{
				return true;
			}
		}
		catch(Exception ex) {
			System.out.println("the exception is occurs in  AdminValidateRepo");
			ex.printStackTrace();
		}
		return false;
	}
	

}
