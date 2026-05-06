package bt.casestudy.service.admin_service;

import bt.casestudy.model.admin_model.Admin;
import bt.casestudy.repository.admin_repository.IAdminRepository;
import bt.casestudy.repository.admin_repository.AdminRepository;

import java.util.List;
import java.util.regex.Pattern;

public class AdminService implements IAdminService {
    private IAdminRepository adminRepository;

    public AdminService() {
        this.adminRepository = new AdminRepository();
    }

    @Override
    public Admin login(String email, String password) {
        if (email == null || email.isEmpty() || password == null || password.isEmpty()) {
            return null;
        }
        
        Admin admin = adminRepository.findByEmail(email);
        if (admin != null && admin.getPassword().equals(password)) {
            return admin;
        }
        return null;
    }

    @Override
    public Admin getAdminById(int id) {
        return adminRepository.findById(id);
    }

    @Override
    public Admin getAdminByEmail(String email) {
        return adminRepository.findByEmail(email);
    }

    @Override
    public List<Admin> getAllAdmins() {
        return adminRepository.findAll();
    }

    @Override
    public boolean saveAdmin(Admin admin) {
        if (admin == null || !isValidEmail(admin.getEmail())) {
            return false;
        }
        return adminRepository.save(admin);
    }

    @Override
    public boolean updateAdmin(Admin admin) {
        if (admin == null || admin.getId() <= 0) {
            return false;
        }
        return adminRepository.update(admin);
    }

    @Override
    public boolean deleteAdmin(int id) {
        if (id <= 0) {
            return false;
        }
        return adminRepository.delete(id);
    }

    @Override
    public boolean isValidEmail(String email) {
        if (email == null || email.isEmpty()) {
            return false;
        }
        String emailRegex = "^[A-Za-z0-9+_.-]+@(.+)$";
        return Pattern.compile(emailRegex).matcher(email).matches();
    }
}
