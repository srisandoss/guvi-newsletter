package com.newsletter.service;

import com.newsletter.entity.MailingList;
import com.newsletter.entity.Subscriber;
import com.newsletter.repository.MailingListRepository;
import com.newsletter.repository.SubscriberRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MailingListService {

    private final MailingListRepository mailingListRepository;
    private final SubscriberRepository subscriberRepository;

    public MailingListService(MailingListRepository mailingListRepository,
                              SubscriberRepository subscriberRepository) {
        this.mailingListRepository = mailingListRepository;
        this.subscriberRepository = subscriberRepository;
    }

    // Create mailing list
    public MailingList createList(MailingList list) {
        return mailingListRepository.save(list);
    }

    // Get all lists
    public List<MailingList> getLists(String userId) {
        return mailingListRepository.findByUserId(userId);
    }

    // Add subscriber
    public Subscriber addSubscriber(String listId, Subscriber sub) {

        if (subscriberRepository.existsByEmailAndMailingListId(sub.getEmail(), listId)) {
            throw new RuntimeException("Duplicate email in this list");
        }

        sub.setMailingListId(listId);
        return subscriberRepository.save(sub);
    }

    // Get subscribers
    public List<Subscriber> getSubscribers(String listId) {
        return subscriberRepository.findByMailingListId(listId);
    }
}