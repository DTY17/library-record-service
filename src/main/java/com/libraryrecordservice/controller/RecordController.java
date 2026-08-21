package com.libraryrecordservice.controller;

import com.libraryrecordservice.service.RecordService;
import com.libraryrecordservice.model.Record;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/records")
public class RecordController {
    private final RecordService recordService;

    public RecordController(RecordService recordService) { this.recordService = recordService; }

    @GetMapping
    public List<Record> getAllRecords() { return recordService.getAllRecords(); }

    @GetMapping("/{id}")
    public Optional<Record> getRecordById(@PathVariable String id) { return recordService.getRecordById(id); }

    @PostMapping
    public Record createRecord(@RequestBody com.libraryrecordservice.model.Record record) { return recordService.createRecord(record); }

    @PutMapping("/{id}")
    public Record updateRecord(@PathVariable String id, @RequestBody com.libraryrecordservice.model.Record record) { return recordService.updateRecord(id, record); }

    @DeleteMapping("/{id}")
    public void deleteRecord(@PathVariable String id) { recordService.deleteRecord(id); }

    @PutMapping("/{id}/changeState")
    public com.libraryrecordservice.model.Record changeState(@PathVariable String id, @RequestParam String state) { return recordService.changeState(id, state); }

    @GetMapping("/user/{userId}")
    public List<Record> getRecordsByUser(@PathVariable String userId) { return recordService.getRecordsByUser(userId); }

    @GetMapping("/book/{bookId}")
    public List<Record> getRecordsByBook(@PathVariable String bookId) { return recordService.getRecordsByBook(bookId); }
}
