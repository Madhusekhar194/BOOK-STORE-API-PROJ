package com.ms.config;

import com.ms.entity.Author;
import com.ms.entity.Book;
import com.ms.repo.AuthorRepository;
import com.ms.repo.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;

@Component
public class DataLoader implements CommandLineRunner {

    @Autowired
    private AuthorRepository authorRepository;

    @Autowired
    private BookRepository bookRepository;

    @Override
    public void run(String... args) throws Exception {
        Author author1 = new Author("John Doe", "john.doe@email.com");
        Author author2 = new Author("Jane Smith", "jane.smith@email.com");
        
        authorRepository.save(author1);
        authorRepository.save(author2);

        Book book1 = new Book("Spring Boot Guide", "978-0123456789", 
            "Comprehensive guide to Spring Boot", new BigDecimal("29.99"), 
            LocalDate.of(2023, 1, 15), author1);
            
        Book book2 = new Book("Java Programming", "978-0987654321", 
            "Learn Java programming", new BigDecimal("39.99"), 
            LocalDate.of(2022, 6, 20), author1);
            
        Book book3 = new Book("REST API Design", "978-1122334455", 
            "Best practices for REST APIs", new BigDecimal("34.99"), 
            LocalDate.of(2023, 3, 10), author2);

        bookRepository.save(book1);
        bookRepository.save(book2);
        bookRepository.save(book3);
    }
}