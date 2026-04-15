package com.newsletter.controller;

import com.newsletter.entity.MailingList;
import com.newsletter.entity.Subscriber;
import com.newsletter.service.MailingListService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/lists")
public class MailingListController {

    private final MailingListService service;

    public MailingListController(MailingListService service) {
        this.service = service;
    }

    // Create list
    @PostMapping
    public MailingList createList(@RequestBody MailingList list) {
        return service.createList(list);
    }

    // Get lists
    @GetMapping("/{userId}")
    public List<MailingList> getLists(@PathVariable String userId) {
        return service.getLists(userId);
    }

    // Add subscriber
    @PostMapping("/{listId}/subscribers")
    public Subscriber addSubscriber(@PathVariable String listId,
                                    @RequestBody Subscriber sub) {
        return service.addSubscriber(listId, sub);
    }

    // Get subscribers
    @GetMapping("/{listId}/subscribers")
    public List<Subscriber> getSubscribers(@PathVariable String listId) {
        return service.getSubscribers(listId);
    }
}