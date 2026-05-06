package bt.casestudy.service.admin_service;

import bt.casestudy.model.admin_model.Admin;

import java.util.List;

public interface IAdminService {
    Admin login(String email, String password);
    Admin getAdminById(int id);
    Admin getAdminByEmail(String email);
    List<Admin> getAllAdmins();
    boolean saveAdmin(Admin admin);
    boolean updateAdmin(Admin admin);
    boolean deleteAdmin(int id);
    boolean isValidEmail(String email);
}
