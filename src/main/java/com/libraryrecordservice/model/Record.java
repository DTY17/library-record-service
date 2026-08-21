package com.libraryrecordservice.model;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "record")
public class Record {
    @Id
    private String id;
    private String userId;
    private String bookId;
    private Date borrowedDate;
    private Date returnedDate;
    private String state; // e.g. BORROWED, RETURNED, OVERDUE

    // Getters and Setters
}