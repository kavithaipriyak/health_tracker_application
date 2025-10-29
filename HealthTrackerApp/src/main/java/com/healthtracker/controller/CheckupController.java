package com.healthtracker.controller;

import com.healthtracker.dto.CheckupDTO;
import com.healthtracker.service.CheckupService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/checkups")
@CrossOrigin(origins = "*")
public class CheckupController {

    @Autowired
    private CheckupService checkupService;

    @PostMapping
    public ResponseEntity<CheckupDTO> createCheckup(@RequestBody CheckupDTO checkupDTO) {
        try {
            CheckupDTO createdCheckup = checkupService.createCheckup(checkupDTO);
            return new ResponseEntity<>(createdCheckup, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping
    public ResponseEntity<List<CheckupDTO>> getAllCheckups() {
        try {
            List<CheckupDTO> checkups = checkupService.getAllCheckups();
            return new ResponseEntity<>(checkups, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/user/{id}")
    public ResponseEntity<List<CheckupDTO>> getCheckupsByUserId(@PathVariable("id") Long userId) {
        try {
            List<CheckupDTO> checkups = checkupService.getCheckupsByUserId(userId);
            return new ResponseEntity<>(checkups, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<CheckupDTO> getCheckupById(@PathVariable("id") Long checkupId) {
        try {
            CheckupDTO checkup = checkupService.getCheckupById(checkupId);
            return new ResponseEntity<>(checkup, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<CheckupDTO> updateCheckup(@PathVariable("id") Long checkupId, @RequestBody CheckupDTO checkupDTO) {
        try {
            CheckupDTO updatedCheckup = checkupService.updateCheckup(checkupId, checkupDTO);
            return new ResponseEntity<>(updatedCheckup, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<HttpStatus> deleteCheckup(@PathVariable("id") Long checkupId) {
        try {
            checkupService.deleteCheckup(checkupId);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}

