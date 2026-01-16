package com.clinic_booking_system.service.Interface;

import com.clinic_booking_system.entity.Role;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public interface RoleService {
    Role createRole (Role role);
    List<Role>  getAllRoles();
    Role getRoleById (int roleId);
    Role updateRoleById (int roleId);
    void deleteRoleById (int roleId);
}
