package com.techtribe.bookstore.data.repository;

import com.techtribe.bookstore.data.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface BookRepository extends JpaRepository<Book, Long> {

    @Query("SELECT DISTINCT s FROM  Book b JOIN b.subjects s ORDER BY s")
    List<String> findAllDistinctSubjects();

    List<Book> findByAuthorContainingIgnoreCase(String author);

    @Query("SELECT DISTINCT b FROM Book b JOIN b.subjects s WHERE LOWER(s) LIKE LOWER(CONCAT('%', :subject, '%'))")
    List<Book> findBySubjectsContainingIgnoreCase(@Param("subject") String subject);

}