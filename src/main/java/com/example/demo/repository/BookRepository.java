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

  // (3) 書籍の編集
  public void update(Book updatedBook) {
    for (int i = 0; i < books.size(); i++) {
      if (books.get(i).getId().equals(updatedBook.getId())) {
        books.set(i, updatedBook);
        return;
      }
    }
  }

  // (4) 書籍の削除
  public Boolean deleteById(Integer id) {
    return books.removeIf(book -> book.getId().equals(id));
  }
}
