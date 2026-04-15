package com.newsletter.repository;

import com.newsletter.entity.MailingList;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface MailingListRepository extends MongoRepository<MailingList, String> {

    List<MailingList> findByUserId(String userId);
}