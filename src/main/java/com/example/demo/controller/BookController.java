package com.example.demo.controller;

import com.example.demo.service.BookService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import com.example.demo.model.Book;

@Controller
@RequestMapping("/books")
public class BookController {

  private final BookService bookService;

  public BookController(BookService bookService) {
    this.bookService = bookService;
  }

  // (1) 書籍リストの表示
  @GetMapping
  public String list(Model model) {
    model.addAttribute("books", bookService.findAll());
    return "books";
  }

  // (2) 書籍の登録
  @PostMapping("/add")
  public String add(@ModelAttribute Book book) {
    bookService.add(book);
    return "redirect:/books";
  }
}
