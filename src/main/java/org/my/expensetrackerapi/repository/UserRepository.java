package org.my.expensetrackerapi.repository;

import org.my.expensetrackerapi.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {}
