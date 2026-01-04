
package service;

import dao.UserDao;
import model.User;
import util.PasswordUtil;

public class AuthService {

    private UserDao userDao = new UserDao();

    public boolean register(String name, String email, String password) {

        if (userDao.findByEmail(email) != null) {
            return false; // already exists
        }

        User user = new User();
        user.setName(name);
        user.setEmail(email);
        user.setPassword(PasswordUtil.hashPassword(password));

        return userDao.save(user);
    }

    public boolean login(String email, String password) {

        User user = userDao.findByEmail(email);
        if (user == null) return false;

        return PasswordUtil.checkPassword(password, user.getPassword());
    }
}
