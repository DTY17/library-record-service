package com.libraryrecordservice.dao;

import com.libraryrecordservice.model.Record;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface RecordDao extends MongoRepository<Record, String> {
    List<Record> findByUserId(String userId);
    List<Record> findByBookId(String bookId);
}
