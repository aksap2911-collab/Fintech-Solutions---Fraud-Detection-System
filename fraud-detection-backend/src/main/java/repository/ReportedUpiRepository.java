package com.finshield.fraud.repository;

import com.finshield.fraud.entity.ReportedUpi;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ReportedUpiRepository extends JpaRepository<ReportedUpi, String> {
}
