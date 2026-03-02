package com.woovalley.learn_spring_boot_with_mysql.repository;

import com.woovalley.learn_spring_boot_with_mysql.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}
