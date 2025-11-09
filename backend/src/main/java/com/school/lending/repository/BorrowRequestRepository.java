package com.school.lending.repository;

import com.school.lending.model.BorrowRequest;
import com.school.lending.model.RequestStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BorrowRequestRepository extends JpaRepository<BorrowRequest, Long> {
    List<BorrowRequest> findByEquipmentIdAndStatus(Long equipmentId, RequestStatus status);
    List<BorrowRequest> findByStudentId(Long studentId);
}
