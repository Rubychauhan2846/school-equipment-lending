package com.school.lending.controller;

import com.school.lending.model.BorrowRequest;
import com.school.lending.model.Equipment;
import com.school.lending.model.RequestStatus;
import com.school.lending.repository.BorrowRequestRepository;
import com.school.lending.repository.EquipmentRepository;
import com.school.lending.repository.UserRepository;
import com.school.lending.model.User;
import com.school.lending.service.BorrowRequestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/requests")
@CrossOrigin(origins = "*")
public class BorrowRequestController {

    @Autowired
    private BorrowRequestService borrowRequestService;

    @PostMapping
    public ResponseEntity<?> create(@RequestBody BorrowRequest req) {
        try {
            return ResponseEntity.ok(borrowRequestService.createRequest(req));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/all")
    public List<BorrowRequest> all() {
        return borrowRequestService.getAllRequests();
    }

    @GetMapping("/student/{id}")
    public List<BorrowRequest> studentRequests(@PathVariable Long id) {
        return borrowRequestService.getStudentRequests(id);
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<BorrowRequest> updateStatus(@PathVariable Long id, @RequestBody Map<String, String> body) {
        RequestStatus status = RequestStatus.valueOf(body.get("status"));
        return ResponseEntity.ok(borrowRequestService.updateStatus(id, status));
    }
}
