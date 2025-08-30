package com.andrewsalygin.graphqldemo.repository;

import com.andrewsalygin.graphqldemo.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository extends JpaRepository<Book, Long> {}
