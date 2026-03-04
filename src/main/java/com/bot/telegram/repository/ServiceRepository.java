package com.bot.telegram.repository;

import com.bot.telegram.model.ServiceNail;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ServiceRepository extends JpaRepository<ServiceNail, Long> {
    Optional<ServiceNail> findByServiceId(Long id);
}
