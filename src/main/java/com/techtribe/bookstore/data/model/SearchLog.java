package com.techtribe.bookstore.data.model;

import com.techtribe.bookstore.data.enums.SearchType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name="search_logs")
@Getter
@Setter
@NoArgsConstructor
public class SearchLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    private SearchType searchType;

    private String requestedBy;
    private String searchTerm;
    private boolean resultFound;
    private Integer resultCount;
    private LocalDateTime createdAt;


}
