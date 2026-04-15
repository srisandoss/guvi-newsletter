package com.newsletter.repository;

import com.newsletter.entity.Subscriber;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface SubscriberRepository extends MongoRepository<Subscriber, String> {

    boolean existsByEmailAndMailingListId(String email, String mailingListId);

    List<Subscriber> findByMailingListId(String mailingListId);
}