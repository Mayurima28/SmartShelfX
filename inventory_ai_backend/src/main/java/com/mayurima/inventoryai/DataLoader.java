package com.mayurima.inventoryai;

import com.mayurima.inventoryai.entity.Role;
import com.mayurima.inventoryai.repository.RoleRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {

    private final RoleRepository roleRepository;

    public DataLoader(RoleRepository roleRepository) {
        this.roleRepository = roleRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        if (roleRepository.count() == 0) {
            Role admin = new Role(); admin.setRoleName("admin"); roleRepository.save(admin);
            Role manager = new Role(); manager.setRoleName("manager"); roleRepository.save(manager);
            Role staff = new Role(); staff.setRoleName("staff"); roleRepository.save(staff);
        }
    }
}
