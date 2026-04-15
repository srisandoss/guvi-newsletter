package com.newsletter.repository;

import com.newsletter.entity.Campaign;
import com.newsletter.entity.Status;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface CampaignRepository extends MongoRepository<Campaign, String> {

    Page<Campaign> findAll(Pageable pageable);

    Page<Campaign> findByStatus(Status status, Pageable pageable);

    List<Campaign> findByStatus(Status status);
}