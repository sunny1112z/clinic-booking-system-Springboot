package com.service.Interface;

import com.entity.Role;

import java.util.List;

public interface RoleService {
    Role createRole (Role role);
    List<Role>  getAllRoles();
    Role getRoleById (Long roleId);
    Role updateRoleById (Long roleId);
    void deleteRoleById (Long roleId);
}
