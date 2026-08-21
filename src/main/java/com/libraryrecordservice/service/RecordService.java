package com.libraryrecordservice.service;

import com.libraryrecordservice.dao.RecordDao;
import com.libraryrecordservice.model.Record;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class RecordService {
    private final RecordDao recordDao;

    public RecordService(RecordDao recordDao) {
        this.recordDao = recordDao;
    }

    public List<Record> getAllRecords() { return recordDao.findAll(); }

    public Optional<Record> getRecordById(String id) { return recordDao.findById(id); }

    public Record createRecord(Record record) { return recordDao.save(record); }

    public Record updateRecord(String id, Record record) {
        record.setId(id);
        return recordDao.save(record);
    }

    public void deleteRecord(String id) { recordDao.deleteById(id); }

    public Record changeState(String id, String state) {
        Record record = recordDao.findById(id).orElseThrow();
        record.setState(state);
        return recordDao.save(record);
    }

    public List<Record> getRecordsByUser(String userId) { return recordDao.findByUserId(userId); }

    public List<Record> getRecordsByBook(String bookId) { return recordDao.findByBookId(bookId); }
}
