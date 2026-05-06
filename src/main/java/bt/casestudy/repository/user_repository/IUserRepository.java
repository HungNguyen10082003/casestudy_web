package bt.casestudy.repository.user_repository;

import bt.casestudy.model.user_model.User;

import java.util.List;

public interface IUserRepository {
    // CRUD Operations
    User findById(int id);
    User findByEmail(String email);
    List<User> findAll();
    boolean save(User user);
    boolean update(User user);
    boolean delete(int id);
    boolean existsByEmail(String email);
}
