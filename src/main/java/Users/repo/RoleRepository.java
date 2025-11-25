package Users.repo;


import org.springframework.data.jpa.repository.JpaRepository;

import com.cheima.users.entities.Role;

public interface RoleRepository extends JpaRepository<Role, Long> {
    Role findByRole(String role);
}