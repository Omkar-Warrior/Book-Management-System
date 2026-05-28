package com.oj.bookproject.repository;

import com.oj.bookproject.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository extends JpaRepository<Book,Long> {
    Book findBookByTitle(String name);

}
