package org.my.expensetrackerapi.repository;

import org.my.expensetrackerapi.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Long> {}