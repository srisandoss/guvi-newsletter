package com.newsletter.service;

import com.newsletter.entity.Campaign;
import com.newsletter.entity.MailingList;
import com.newsletter.entity.Status;
import com.newsletter.entity.Subscriber;
import com.newsletter.repository.CampaignRepository;
import com.newsletter.repository.MailingListRepository;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class CampaignScheduler {

    private final CampaignRepository campaignRepository;
    private final MailingListRepository mailingListRepository;

    public CampaignScheduler(CampaignRepository campaignRepository,
                             MailingListRepository mailingListRepository) {
        this.campaignRepository = campaignRepository;
        this.mailingListRepository = mailingListRepository;
    }

    @Scheduled(fixedRate = 30000)
    public void processScheduledCampaigns() {

        List<Campaign> campaigns =
                campaignRepository.findByStatus(Status.SCHEDULED);

        for (Campaign campaign : campaigns) {

            if (campaign.getScheduledTime() != null &&
                    campaign.getScheduledTime().isBefore(LocalDateTime.now())) {

                System.out.println("Processing campaign: " + campaign.getName());

                // 🔹 Get mailing list
                MailingList list = mailingListRepository
                        .findById(campaign.getMailingListId())
                        .orElse(null);

                if (list != null && list.getSubscribers() != null) {

                    for (Subscriber sub : list.getSubscribers()) {

                        System.out.println("Sending email to: " + sub.getEmail());
                        System.out.println("Subject: " + campaign.getSubject());
                        System.out.println("Content: " + campaign.getContent());
                        System.out.println("---------------------------");
                    }
                }

                // 🔹 Update status
                campaign.setStatus(Status.SENT);
                campaignRepository.save(campaign);
            }
        }
    }
}