package com.techtribe.bookstore.service;

import com.techtribe.bookstore.data.enums.SearchType;
import com.techtribe.bookstore.data.model.SearchLog;
import com.techtribe.bookstore.data.repository.SearchLogRepository;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
@Service
@AllArgsConstructor
public class SearchLogServiceImpl  implements SearchLogService{

    private final SearchLogRepository searchLogRepository;

    @Override
    public void log(SearchType searchType, String searchTerm, String requestedBy, int resultCount) {
        //TODO:refactor
        SearchLog searchEntry = new SearchLog();
        searchEntry.setSearchType(searchType);
        searchEntry.setSearchTerm(searchTerm);
        searchEntry.setResultCount(resultCount);
        searchEntry.setCreatedAt(LocalDateTime.now());
        searchLogRepository.save(searchEntry);
    }

    @Override
    public Page<SearchLog> getALlLogs(Pageable pageable) {
        return searchLogRepository.findAll(pageable);
    }

    @Override
    public List<SearchLog> getLogsByUser(String requestedBy) {
        return searchLogRepository.findByRequestedBy(requestedBy);
    }

    @Override
    public List<SearchLog> getFailedSearches() {
        return searchLogRepository.findByResultFoundFalse();
    }
}
