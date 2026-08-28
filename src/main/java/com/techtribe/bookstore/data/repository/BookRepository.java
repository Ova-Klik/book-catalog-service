package com.techtribe.bookstore.data.repository;

import com.techtribe.bookstore.data.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface BookRepository extends JpaRepository<Book, Long> {

    List<Book> findByAuthorContainingIgnoreCase(String author);

    List<Book> findBySubjectsContainingIgnoreCase(String subject);
}