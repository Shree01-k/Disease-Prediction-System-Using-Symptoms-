package org.techhub.repository;

import java.util.ArrayList;
import java.util.List;
import org.techhub.Model.User;
import org.techhub.dbConfig.DBInitilize;

public class UserRepoImpl extends DBInitilize implements UserRepo {

	@Override
	public boolean addUser(User user) {
		try {
			pstmt = conn.prepareStatement("INSERT INTO user(username, password) VALUES(?, ?)");
			pstmt.setString(1, user.getUsername());
			pstmt.setString(2, user.getPassword());
			return pstmt.executeUpdate() > 0;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return false;
	}

	@Override
	public List<User> viewAllUsers() {
		List<User> users = new ArrayList<>();
		try {
			pstmt = conn.prepareStatement("SELECT * FROM user");
			rs = pstmt.executeQuery();
			while (rs.next()) {
				users.add(new User(rs.getInt("uid"), rs.getString("username"), rs.getString("password")));
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return users;
	}

	@Override
	public boolean updateUser(User user) {
		try {
			pstmt = conn.prepareStatement("UPDATE user SET username=?, password=? WHERE uid=?");
			pstmt.setString(1, user.getUsername());
			pstmt.setString(2, user.getPassword());
			pstmt.setInt(3, user.getUid());
			return pstmt.executeUpdate() > 0;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return false;
	}

	@Override
	public boolean deleteUser(int uid) {
		try {
			pstmt = conn.prepareStatement("DELETE FROM user WHERE uid=?");
			pstmt.setInt(1, uid);
			return pstmt.executeUpdate() > 0;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return false;
	}

	@Override
	public boolean verifyUserLogin(User user) {
		try {
			pstmt = conn.prepareStatement("SELECT * FROM user WHERE username=? AND password=?");
			pstmt.setString(1, user.getUsername());
			pstmt.setString(2, user.getPassword());
			rs = pstmt.executeQuery();
			return rs.next();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return false;
	}
}