package one_to_many.useradresses.one_to_many.repositories;

import one_to_many.useradresses.one_to_many.Entity.Adress;
import one_to_many.useradresses.one_to_many.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AddressRepository extends JpaRepository<Adress, Long> {
    List<Adress> findByUser(User user);
}
