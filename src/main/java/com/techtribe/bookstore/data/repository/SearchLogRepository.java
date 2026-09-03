package com.techtribe.bookstore.data.repository;

import com.techtribe.bookstore.data.model.SearchLog;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SearchLogRepository extends JpaRepository<SearchLog, Long> {

    Page<SearchLog> findAll(Pageable pageable);
    List<SearchLog> findByRequestedBy(String requestedBy);
    List<SearchLog> findByResultFoundFalse();
}
