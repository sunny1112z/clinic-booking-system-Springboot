package com.service.Implementation;

import com.entity.Role;
import com.repository.RoleRepository;
import com.service.Interface.RoleService;

import java.util.List;

public class RoleServiceImpl implements RoleService  {
    private final RoleRepository repository;
    public  RoleServiceImpl( RoleRepository repository){
        this.repository =repository;
    }
    @Override
    public Role createRole(Role role) {
        if (repository.findByRoleName(role.getRoleName()).isPresent()){
            throw  new RuntimeException("Role already exits :" + role.getRoleName());
        }
        return repository.save(role);
    }

    @Override
    public List<Role> getAllRoles() {
        return repository.getAll();
    }

    @Override
    public Role getRoleById(Long roleId) {
        return null;
    }

    @Override
    public Role updateRoleById(Long roleId) {
        return null;
    }

    @Override
    public void deleteRoleById(Long roleId) {

    }
}
