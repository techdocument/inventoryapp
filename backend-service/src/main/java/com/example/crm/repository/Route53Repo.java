package com.example.crm.repository;

import com.example.crm.model.Route53Resource;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface Route53Repo extends JpaRepository<Route53Resource, Long> {
    List<Route53Resource> findByDomainNameContainingIgnoreCase(String domainName);
}