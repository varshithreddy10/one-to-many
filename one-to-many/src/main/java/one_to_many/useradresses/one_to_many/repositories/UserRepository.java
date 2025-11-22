package one_to_many.useradresses.one_to_many.repositories;

import one_to_many.useradresses.one_to_many.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
}
