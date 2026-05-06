package bt.casestudy.service.user_service;

import bt.casestudy.model.user_model.User;

import java.util.List;

public interface IUserService {
    User login(String email, String password);
    User register(User user);
    User getUserById(int id);
    User getUserByEmail(String email);
    List<User> getAllUsers();
    boolean updateUser(User user);
    boolean deleteUser(int id);
    boolean isValidEmail(String email);
    boolean isPasswordStrong(String password);
}
