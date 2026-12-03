package com.example.demo.service;

import com.example.demo.model.Book;
import com.example.demo.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {

  private final BookRepository bookRepository;

  public BookService(BookRepository bookRepository) {
    this.bookRepository = bookRepository;
  }

  public List<Book> findAll() {
    return bookRepository.findAll();
  }

  public Book add(Book book) {
    return bookRepository.save(book);
  }

  // (3) 書籍の編集
  public void update(Book book) {
    bookRepository.update(book);
  }

  // (4) 書籍の削除
  public Boolean delete(Integer id) {
    return bookRepository.deleteById(id);
  }
}
