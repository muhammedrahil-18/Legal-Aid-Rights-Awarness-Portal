package com.legalaid.portal.config;

import com.legalaid.portal.entity.AdminUser;
import com.legalaid.portal.repository.AdminUserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

/**
 * Bootstraps an initial admin account using environment/property configuration
 * ONLY when no admin user exists yet. Never hardcodes credentials in Java source.
 */
@Component
public class AdminBootstrapRunner implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(AdminBootstrapRunner.class);

    private final AdminUserRepository adminUserRepository;
    private final PasswordEncoder passwordEncoder;

    @Value("${app.admin.bootstrap-username:admin}")
    private String bootstrapUsername;

    @Value("${app.admin.bootstrap-password:}")
    private String bootstrapPassword;

    public AdminBootstrapRunner(AdminUserRepository adminUserRepository, PasswordEncoder passwordEncoder) {
        this.adminUserRepository = adminUserRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        if (adminUserRepository.count() == 0 && bootstrapPassword != null && !bootstrapPassword.isBlank()) {
            AdminUser admin = new AdminUser();
            admin.setUsername(bootstrapUsername.trim());
            admin.setPasswordHash(passwordEncoder.encode(bootstrapPassword));
            admin.setRole("ROLE_ADMIN");
            adminUserRepository.save(admin);
            log.info("Initialized default admin user '{}'. Change the bootstrap password in production.", bootstrapUsername);
        }
    }
}
