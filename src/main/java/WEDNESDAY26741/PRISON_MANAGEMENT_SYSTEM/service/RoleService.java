package WEDNESDAY26741.PRISON_MANAGEMENT_SYSTEM.service;

import WEDNESDAY26741.PRISON_MANAGEMENT_SYSTEM.entity.Role;
import WEDNESDAY26741.PRISON_MANAGEMENT_SYSTEM.repository.RoleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class RoleService {

    @Autowired
    private RoleRepository roleRepository;

    public Role save(Role role) {
        if (roleRepository.existsByName(role.getName())) {
            throw new IllegalStateException("Role '" + role.getName() + "' already exists!");
        }
        return roleRepository.save(role);
    }

    @Transactional(readOnly = true)
    public List<Role> findAll() {
        return roleRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Optional<Role> findById(Long id) {
        return roleRepository.findById(id);
    }

    public void deleteById(Long id) {
        roleRepository.deleteById(id);
    }
}


