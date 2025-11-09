package com.school.lending.service;

import com.school.lending.model.BorrowRequest;
import com.school.lending.model.Equipment;
import com.school.lending.model.RequestStatus;
import com.school.lending.repository.BorrowRequestRepository;
import com.school.lending.repository.EquipmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BorrowRequestService {

    @Autowired
    private BorrowRequestRepository borrowRequestRepo;

    @Autowired
    private EquipmentRepository equipmentRepo;

    public BorrowRequest createRequest(BorrowRequest request) {
        Equipment equipment = equipmentRepo.findById(request.getEquipmentId())
                .orElseThrow(() -> new RuntimeException("Equipment not found"));

        // Prevent overlapping bookings
        List<BorrowRequest> active = borrowRequestRepo
                .findByEquipmentIdAndStatus(equipment.getId(), RequestStatus.APPROVED);

        boolean isOverlapping = active.stream().anyMatch(r ->
                !(request.getEndDate().isBefore(r.getStartDate()) || request.getStartDate().isAfter(r.getEndDate()))
        );

        if (isOverlapping) {
            throw new RuntimeException("Item already booked for this time range!");
        }

        request.setStatus(RequestStatus.PENDING);
        return borrowRequestRepo.save(request);
    }

    public List<BorrowRequest> getAllRequests() {
        return borrowRequestRepo.findAll();
    }

    public BorrowRequest updateStatus(Long id, RequestStatus newStatus) {
        BorrowRequest req = borrowRequestRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Request not found"));

        req.setStatus(newStatus);

        // update inventory on approval or return
        if (newStatus == RequestStatus.APPROVED) {
            Equipment eq = equipmentRepo.findById(req.getEquipmentId()).get();
            if (eq.getAvailableQuantity() <= 0)
                throw new RuntimeException("No items available!");
            eq.setAvailableQuantity(eq.getAvailableQuantity() - 1);
            equipmentRepo.save(eq);
        } else if (newStatus == RequestStatus.RETURNED) {
            Equipment eq = equipmentRepo.findById(req.getEquipmentId()).get();
            eq.setAvailableQuantity(eq.getAvailableQuantity() + 1);
            equipmentRepo.save(eq);
        }

        return borrowRequestRepo.save(req);
    }

    public List<BorrowRequest> getStudentRequests(Long studentId) {
        return borrowRequestRepo.findByStudentId(studentId);
    }
}
