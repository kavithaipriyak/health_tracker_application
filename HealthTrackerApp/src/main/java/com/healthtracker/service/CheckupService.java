package com.healthtracker.service;

import com.healthtracker.dto.CheckupDTO;
import com.healthtracker.dto.TestResultDTO;
import com.healthtracker.model.Checkup;
import com.healthtracker.model.User;
import com.healthtracker.repository.CheckupRepository;
import com.healthtracker.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class CheckupService {

    @Autowired
    private CheckupRepository checkupRepository;

    @Autowired
    private UserRepository userRepository;

    public CheckupDTO createCheckup(CheckupDTO checkupDTO) {
        User user = userRepository.findById(checkupDTO.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found with id: " + checkupDTO.getUserId()));

        Checkup checkup = new Checkup();
        checkup.setUser(user);
        checkup.setCheckupDate(checkupDTO.getCheckupDate());
        checkup.setDoctorName(checkupDTO.getDoctorName());
        checkup.setClinicName(checkupDTO.getClinicName());
        checkup.setNotes(checkupDTO.getNotes());

        Checkup savedCheckup = checkupRepository.save(checkup);
        return convertToDTO(savedCheckup);
    }

    public List<CheckupDTO> getAllCheckups() {
        return checkupRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public List<CheckupDTO> getCheckupsByUserId(Long userId) {
        return checkupRepository.findByUserUserIdOrderByCheckupDateDesc(userId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public CheckupDTO getCheckupById(Long checkupId) {
        Checkup checkup = checkupRepository.findById(checkupId)
                .orElseThrow(() -> new RuntimeException("Checkup not found with id: " + checkupId));
        return convertToDTO(checkup);
    }

    public CheckupDTO updateCheckup(Long checkupId, CheckupDTO checkupDTO) {
        Checkup checkup = checkupRepository.findById(checkupId)
                .orElseThrow(() -> new RuntimeException("Checkup not found with id: " + checkupId));

        checkup.setCheckupDate(checkupDTO.getCheckupDate());
        checkup.setDoctorName(checkupDTO.getDoctorName());
        checkup.setClinicName(checkupDTO.getClinicName());
        checkup.setNotes(checkupDTO.getNotes());

        Checkup updatedCheckup = checkupRepository.save(checkup);
        return convertToDTO(updatedCheckup);
    }

    public void deleteCheckup(Long checkupId) {
        if (!checkupRepository.existsById(checkupId)) {
            throw new RuntimeException("Checkup not found with id: " + checkupId);
        }
        checkupRepository.deleteById(checkupId);
    }

    private CheckupDTO convertToDTO(Checkup checkup) {
        CheckupDTO dto = new CheckupDTO();
        dto.setCheckupId(checkup.getCheckupId());
        dto.setUserId(checkup.getUser().getUserId());
        dto.setCheckupDate(checkup.getCheckupDate());
        dto.setDoctorName(checkup.getDoctorName());
        dto.setClinicName(checkup.getClinicName());
        dto.setNotes(checkup.getNotes());
        
        if (checkup.getTestResults() != null) {
            List<TestResultDTO> testResultDTOs = checkup.getTestResults().stream()
                    .map(tr -> {
                        TestResultDTO trDTO = new TestResultDTO();
                        trDTO.setTestId(tr.getTestId());
                        trDTO.setCheckupId(tr.getCheckup().getCheckupId());
                        trDTO.setTestName(tr.getTestName());
                        trDTO.setResultValue(tr.getResultValue());
                        trDTO.setNormalRange(tr.getNormalRange());
                        trDTO.setRemarks(tr.getRemarks());
                        return trDTO;
                    })
                    .collect(Collectors.toList());
            dto.setTestResults(testResultDTOs);
        }
        
        return dto;
    }
}

