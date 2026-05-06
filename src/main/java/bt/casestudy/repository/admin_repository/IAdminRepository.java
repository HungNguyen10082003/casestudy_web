package bt.casestudy.repository.admin_repository;

import bt.casestudy.model.admin_model.Admin;

import java.util.List;

public interface IAdminRepository {
    Admin findById(int id);
    Admin findByEmail(String email);
    List<Admin> findAll();
    boolean save(Admin admin);
    boolean update(Admin admin);
    boolean delete(int id);
    boolean existsByEmail(String email);
}
