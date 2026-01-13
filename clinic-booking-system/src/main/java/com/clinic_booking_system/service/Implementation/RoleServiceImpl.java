package com.clinic_booking_system.service.Implementation;

import com.clinic_booking_system.entity.Role;
import com.clinic_booking_system.exception.ResourceAlreadyExistsException;
import com.clinic_booking_system.repository.RoleRepository;
import com.clinic_booking_system.service.Interface.RoleService;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class RoleServiceImpl implements RoleService  {
    private final RoleRepository repository;
    public  RoleServiceImpl( RoleRepository repository){
        this.repository =repository;
    }
    @Override
    public Role createRole(Role role) {
        if (repository.findByRoleName(role.getRoleName()).isPresent()){
            throw  new ResourceAlreadyExistsException("Role",role.getRoleName());
        }
        return repository.save(role);
    }

    @Override
    public List<Role> getAllRoles() {
        return repository.findAll();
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
