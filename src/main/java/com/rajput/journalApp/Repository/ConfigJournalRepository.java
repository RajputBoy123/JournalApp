package com.rajput.journalApp.Repository;

import com.rajput.journalApp.entity.ConfigJournalAppEntity;
import com.rajput.journalApp.entity.JournalEntry;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ConfigJournalRepository extends MongoRepository<ConfigJournalAppEntity, ObjectId> {

}
