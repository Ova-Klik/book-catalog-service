package com.techtribe.bookstore.service;

import com.techtribe.bookstore.data.enums.SearchType;
import com.techtribe.bookstore.data.model.SearchLog;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface SearchLogService {
    void log (SearchType searchType, String searchTerm, String requestedBy, int resultCount);
    Page<SearchLog> getALlLogs (Pageable pageable);
    List<SearchLog> getLogsByUser(String requestedBy);
    List<SearchLog> getFailedSearches();

}
