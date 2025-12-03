package org.techhub.repository;

import org.techhub.Model.AdminLogin;

public interface ValidateAdminRepo {

	boolean verifyAdminLogin(AdminLogin Login);
}
