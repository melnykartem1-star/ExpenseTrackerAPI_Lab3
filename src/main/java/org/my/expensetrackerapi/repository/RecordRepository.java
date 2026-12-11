package org.my.expensetrackerapi.repository;

import org.my.expensetrackerapi.entity.ExpenseRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface RecordRepository extends JpaRepository<ExpenseRecord, Long> {
    @Query("""
            SELECT r FROM ExpenseRecord r
            WHERE (:userId IS NULL OR r.user.id = :userId)
              AND (:categoryId IS NULL OR r.category.id = :categoryId)
            """)
    List<ExpenseRecord> findByFilters(@Param("userId") Long userId, @Param("categoryId") Long categoryId);
}
