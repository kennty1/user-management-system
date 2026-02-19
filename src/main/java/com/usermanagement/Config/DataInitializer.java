package com.usermanagement.config;

import com.usermanagement.Entity.Role;
import com.usermanagement.repository.RoleRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class DataInitializer implements CommandLineRunner {

    private final RoleRepository roleRepository;

    @Override
    public void run(String... args) throws Exception {
        // Check if roles already exist
        if (roleRepository.count() == 0) {
            log.info("Initializing default roles...");

            // Create ROLE_USER
            Role roleUser = new Role();
            roleUser.setName(Role.RoleName.ROLE_USER);
            roleUser.setDescription("Default user role");
            roleRepository.save(roleUser);

            // Create ROLE_ADMIN
            Role roleAdmin = new Role();
            roleAdmin.setName(Role.RoleName.ROLE_ADMIN);
            roleAdmin.setDescription("Administrator role");
            roleRepository.save(roleAdmin);

            // Create ROLE_MODERATOR
            Role roleModerator = new Role();
            roleModerator.setName(Role.RoleName.ROLE_MODERATOR);
            roleModerator.setDescription("Moderator role");
            roleRepository.save(roleModerator);

            log.info("✅ Default roles created successfully!");
            log.info("   - ROLE_USER");
            log.info("   - ROLE_ADMIN");
            log.info("   - ROLE_MODERATOR");
        } else {
            log.info(" Roles already exist in database. Skipping initialization.");
        }
    }
}