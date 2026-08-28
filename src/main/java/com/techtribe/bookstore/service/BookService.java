package com.techtribe.bookstore.service;

import com.techtribe.bookstore.dtos.GutenbergBookDto;
import com.techtribe.bookstore.dtos.GutenbergResponseDto;
import com.techtribe.bookstore.data.model.Book;
import com.techtribe.bookstore.data.repository.BookRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.List;

@Service
public class BookService {

    private static final Logger log = LoggerFactory.getLogger(BookService.class);

    private final BookRepository bookRepository;
    private final RestClient gutenbergRestClient;

    @Autowired
    public BookService(BookRepository bookRepository, RestClient gutendexRestClient) {
        this.bookRepository = bookRepository;
        this.gutenbergRestClient = gutendexRestClient;
    }

    public List<Book> getBooksByCategory(String category) {
        if (category == null || category.isBlank()) {
            throw new IllegalArgumentException("Category must not be empty");
        }

        log.info("Checking local DB for category: {}", category);
        List<Book> local = bookRepository.findBySubjectsContainingIgnoreCase(category);
        if (!local.isEmpty()) {
            log.info("Found {} book(s) locally for category: {}", local.size(), category);
            return local;
        }

        log.info("No local results for category: {}. Falling back to Gutendex.", category);
        return fetchAndPersist("topic", category);
    }

    public List<Book> getBooksByAuthor(String authorName) {
        if (authorName == null || authorName.isBlank()) {
            throw new IllegalArgumentException("Author name must not be empty");
        }

        log.info("Checking local DB for author: {}", authorName);
        List<Book> local = bookRepository.findByAuthorContainingIgnoreCase(authorName);
        if (!local.isEmpty()) {
            log.info("Found {} book(s) locally for author: {}", local.size(), authorName);
            return local;
        }

        log.info("No local results for author: {}. Falling back to Gutenberg.", authorName);
        return fetchAndPersist("search", authorName);
    }

    private List<Book> fetchAndPersist(String paramName, String value) {
        log.info("Calling Gutenberg: {}={}", paramName, value);

        try {
            GutenbergResponseDto response = gutenbergRestClient.get()
                    .uri(uriBuilder -> uriBuilder
                            .path("/books/")
                            .queryParam(paramName, value)
                            .build())
                    .retrieve()
                    .body(GutenbergResponseDto.class);

            int resultCount = (response != null && response.getResults() != null)
                    ? response.getResults().size()
                    : 0;
            log.info("Gutenberg returned {} result(s) for {}={}", resultCount, paramName, value);

            if (resultCount == 0) {
                return List.of();
            }

            List<Book> books = response.getResults().stream()
                    .map(this::mapToBook)
                    .toList();

            List<Book> saved = bookRepository.saveAll(books);
            log.info("Persisted {} book(s) to DB", saved.size());
            return saved;

        } catch (Exception e) {
            log.error("Gutenberg call failed for {}={}", paramName, value, e);
            throw e;
        }

    }

    private Book mapToBook(GutenbergBookDto dto) {
        Book book = new Book();
        book.setGutenbergId(dto.getId());
        book.setTitle(dto.getTitle());

        String author = dto.getAuthors() != null && !dto.getAuthors().isEmpty()
                ? dto.getAuthors().get(0).getName()
                : "Unknown";
        book.setAuthor(author);

        book.setSubjects(dto.getSubjects());
        book.setDownloadCount(dto.getDownloadCount());
        book.setCoverImageUrl(dto.getCoverImage());

        return book;
    }

    public Page<Book> getAllBooks(Pageable pageable) {
        return bookRepository.findAll(pageable);
    }
}