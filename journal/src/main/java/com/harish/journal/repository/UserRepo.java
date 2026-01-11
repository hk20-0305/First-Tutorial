package com.harish.journal.repository;

import com.harish.journal.entity.JournalEntry;
import com.harish.journal.entity.User;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface UserRepo extends MongoRepository<User, ObjectId> {
  User findByUserName(String userName);

  void deleteByUserName(String userName);
}
