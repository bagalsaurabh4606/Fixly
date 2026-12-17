package com.servicebookingmanagemenet.fixly.user.repository;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.servicebookingmanagemenet.fixly.user.entity.*;

public interface UserRepository extends JpaRepository<User , Long>{
	
	Optional<User> findByEmail(String email);
	
	boolean existsByEmail(String email);

}
