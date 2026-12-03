package com.example.demo.repository;

import com.example.demo.model.Book;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class BookRepository {

  private final List<Book> books = new ArrayList<>();
  private int nextId = 1;

  public BookRepository() {
    // 初期データ (React 版の useState の初期値に相当)
    books.add(new Book(nextId++, "本1", "著者1"));
    books.add(new Book(nextId++, "本2", "著者2"));
    books.add(new Book(nextId++, "本3", "著者3"));
  }

  public List<Book> findAll() {
    return new ArrayList<>(books);
  }

  public Book save(Book book) {
    book.setId(nextId++);
    books.add(book);
    return book;
  }
}
