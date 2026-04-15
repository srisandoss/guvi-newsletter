package com.newsletter.service;

import com.newsletter.entity.Campaign;
import com.newsletter.entity.Status;
import com.newsletter.repository.CampaignRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class CampaignService {

    private final CampaignRepository campaignRepository;

    public CampaignService(CampaignRepository campaignRepository) {
        this.campaignRepository = campaignRepository;
    }

    public Page<Campaign> getCampaigns(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return campaignRepository.findAll(pageable);
    }

    public Page<Campaign> getCampaignsByStatus(Status status, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return campaignRepository.findByStatus(status, pageable);
    }

    public Campaign saveCampaign(Campaign campaign) {
        return campaignRepository.save(campaign);
    }
}