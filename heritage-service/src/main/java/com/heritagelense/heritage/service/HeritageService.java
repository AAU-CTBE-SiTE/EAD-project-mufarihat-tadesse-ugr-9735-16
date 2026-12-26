package com.heritagelense.heritage.service;

import com.heritagelense.heritage.dto.HeritageRequest;
import com.heritagelense.heritage.entity.Heritage;
import com.heritagelense.heritage.enums.HeritageStatus;
import com.heritagelense.heritage.repository.HeritageRepository;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@Transactional
public class HeritageService {

    private final HeritageRepository heritageRepository;

    public HeritageService(HeritageRepository heritageRepository) {
        this.heritageRepository = heritageRepository;
    }

    // Create a new heritage record
    public Heritage createHeritage(HeritageRequest request) {

        Heritage heritage = new Heritage();

        heritage.setTitle(request.title());
        heritage.setDescription(request.description());
        heritage.setCategory(request.category());
        heritage.setRegion(request.region());
        heritage.setLocation(request.location());
        heritage.setCulturalSignificance(request.culturalSignificance());

        heritage.setStatus(HeritageStatus.DRAFT);

        return heritageRepository.save(heritage);
    }

    // Get all approved heritage records
    @Transactional(readOnly = true)
    public List<Heritage> getApprovedHeritage() {

        return heritageRepository.findByStatus(
                HeritageStatus.APPROVED
        );
    }

    // Get one heritage record by ID
    @Transactional(readOnly = true)
    public Heritage getHeritageById(Long id) {

        return heritageRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Heritage record not found"
                ));
    }

    // Update an existing heritage record
    public Heritage updateHeritage(Long id, HeritageRequest request) {

        Heritage heritage = getHeritageById(id);

        if (heritage.getStatus() != HeritageStatus.DRAFT &&
                heritage.getStatus() != HeritageStatus.REJECTED) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Only draft or rejected records can be updated"
            );
        }

        heritage.setTitle(request.title());
        heritage.setDescription(request.description());
        heritage.setCategory(request.category());
        heritage.setRegion(request.region());
        heritage.setLocation(request.location());
        heritage.setCulturalSignificance(request.culturalSignificance());

        heritage.setStatus(HeritageStatus.DRAFT);

        return heritageRepository.save(heritage);
    }

    // Delete a draft or rejected record
    public void deleteHeritage(Long id) {

        Heritage heritage = getHeritageById(id);

        if (heritage.getStatus() != HeritageStatus.DRAFT &&
                heritage.getStatus() != HeritageStatus.REJECTED) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Only draft or rejected records can be deleted"
            );
        }

        heritageRepository.delete(heritage);
    }

    // Submit a heritage record for review
    public Heritage submitHeritage(Long id) {

        Heritage heritage = getHeritageById(id);

        if (heritage.getStatus() != HeritageStatus.DRAFT &&
                heritage.getStatus() != HeritageStatus.REJECTED) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Only draft or rejected records can be submitted"
            );
        }

        heritage.setStatus(HeritageStatus.SUBMITTED);

        return heritageRepository.save(heritage);
    }

    // Get heritage records awaiting admin review
    @Transactional(readOnly = true)
    public List<Heritage> getSubmittedHeritage() {
        return heritageRepository.findByStatus(
                HeritageStatus.SUBMITTED
        );
    }

    // Approve a submitted heritage record
    public Heritage approveHeritage(Long id) {

        Heritage heritage = getHeritageById(id);

        if (heritage.getStatus() != HeritageStatus.SUBMITTED &&
                heritage.getStatus() != HeritageStatus.UNDER_REVIEW) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Only submitted or under-review records can be approved"
            );
        }

        heritage.setStatus(HeritageStatus.APPROVED);

        return heritageRepository.save(heritage);
    }

    // Reject a submitted heritage record
    public Heritage rejectHeritage(Long id) {

        Heritage heritage = getHeritageById(id);

        if (heritage.getStatus() != HeritageStatus.SUBMITTED &&
                heritage.getStatus() != HeritageStatus.UNDER_REVIEW) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Only submitted or under-review records can be rejected"
            );
        }

        heritage.setStatus(HeritageStatus.REJECTED);

        return heritageRepository.save(heritage);
    }
}