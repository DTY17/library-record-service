package com.libraryrecordservice.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RecordDto {
    private String id;
    private String userId;
    private String bookId;
    private Date borrowedDate;
    private Date returnedDate;
    private String state;

    // Getters and Setters
}