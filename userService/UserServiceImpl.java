package com.userService;

import com.UserDao.UserDao;
import com.UserDao.UserDaoImpl;

public class UserServiceImpl implements UserService {
private UserDao dao=new UserDaoImpl();

	@Override
	public String login(String username, String password) {
				return dao.validateUser(username, password);
	}

}
