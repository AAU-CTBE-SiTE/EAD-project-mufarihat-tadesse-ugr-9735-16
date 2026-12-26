package com.heritagelense.heritage.repository;

import com.heritagelense.heritage.entity.Heritage;
import com.heritagelense.heritage.enums.HeritageStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface HeritageRepository extends JpaRepository<Heritage, Long> {

    List<Heritage> findByStatus(HeritageStatus status);
}