package org.techhub.repository;

import java.util.List;
import org.techhub.Model.User;

public interface UserRepo {
	boolean addUser(User user);

	List<User> viewAllUsers();

	boolean updateUser(User user);

	boolean deleteUser(int uid);

	boolean verifyUserLogin(User user);
}