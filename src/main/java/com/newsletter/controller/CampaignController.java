package com.newsletter.controller;

import com.newsletter.entity.Campaign;
import com.newsletter.entity.Status;
import com.newsletter.service.CampaignService;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/campaigns")
public class CampaignController {

    private final CampaignService service;

    public CampaignController(CampaignService service) {
        this.service = service;
    }

    @GetMapping
    public Page<Campaign> getCampaigns(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size) {

        return service.getCampaigns(page, size);
    }

    @GetMapping("/status/{status}")
    public Page<Campaign> getByStatus(
            @PathVariable Status status,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size) {

        return service.getCampaignsByStatus(status, page, size);
    }

    @PostMapping
    public Campaign createCampaign(@RequestBody Campaign campaign) {
        return service.saveCampaign(campaign);
    }
}