package bt.casestudy.service.user_service;

import bt.casestudy.model.user_model.User;
import bt.casestudy.repository.user_repository.IUserRepository;
import bt.casestudy.repository.user_repository.UserRepository;

import java.util.List;
import java.util.regex.Pattern;

public class UserService implements IUserService {
    private IUserRepository userRepository;

    public UserService() {
        this.userRepository = new UserRepository();
    }

    @Override
    public User login(String email, String password) {
        if (email == null || email.isEmpty() || password == null || password.isEmpty()) {
            return null;
        }
        
        User user = userRepository.findByEmail(email);
        if (user != null && user.getPassword().equals(password)) {
            return user;
        }
        return null;
    }

    @Override
    public User register(User user) {
        if (user == null || !isValidEmail(user.getEmail()) || !isPasswordStrong(user.getPassword())) {
            return null;
        }
        
        if (userRepository.existsByEmail(user.getEmail())) {
            return null;
        }
        
        user.setRole("USER");
        if (userRepository.save(user)) {
            return userRepository.findByEmail(user.getEmail());
        }
        return null;
    }

    @Override
    public User getUserById(int id) {
        return userRepository.findById(id);
    }

    @Override
    public User getUserByEmail(String email) {
        return userRepository.findByEmail(email);
    }

    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @Override
    public boolean updateUser(User user) {
        if (user == null || user.getId() <= 0) {
            return false;
        }
        return userRepository.update(user);
    }

    @Override
    public boolean deleteUser(int id) {
        if (id <= 0) {
            return false;
        }
        return userRepository.delete(id);
    }

    @Override
    public boolean isValidEmail(String email) {
        if (email == null || email.isEmpty()) {
            return false;
        }
        String emailRegex = "^[A-Za-z0-9+_.-]+@(.+)$";
        return Pattern.compile(emailRegex).matcher(email).matches();
    }

    @Override
    public boolean isPasswordStrong(String password) {
        if (password == null || password.length() < 6) {
            return false;
        }
        return true;
    }
}
