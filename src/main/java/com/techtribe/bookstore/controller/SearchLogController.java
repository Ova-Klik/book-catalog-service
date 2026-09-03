package com.techtribe.bookstore.controller;

import com.techtribe.bookstore.data.model.SearchLog;
import com.techtribe.bookstore.service.SearchLogService;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/search-logs")
@AllArgsConstructor
public class SearchLogController {

    private final SearchLogService searchLogService;

    @GetMapping
    public ResponseEntity<Page<SearchLog>> getAllLogs(Pageable pageable) {
        return ResponseEntity.ok(searchLogService.getALlLogs(pageable));
    }


    @GetMapping("/user/{requestBy}")
    public ResponseEntity<List<SearchLog>> getLogsByUser(@PathVariable String requestedBy) {
        return ResponseEntity.ok(searchLogService.getLogsByUser(requestedBy));
    }

    @GetMapping("/failed")
    public ResponseEntity<List<SearchLog>> getFailedSearches(){
        return ResponseEntity.ok(searchLogService.getFailedSearches());
    }



}
