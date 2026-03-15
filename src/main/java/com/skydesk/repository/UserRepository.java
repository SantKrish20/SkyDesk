package com.skydesk.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.skydesk.model.User;

public interface UserRepository extends JpaRepository<User,Integer>{

    User findByUsernameAndPassword(String username,String password);

}