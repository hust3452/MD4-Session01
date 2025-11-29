package com.example.demo.controller;

import com.example.demo.model.Book;
import com.example.demo.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/books")
public class HomeController {
    @Autowired
    private BookService bookService;

    @GetMapping
    public String home(Model model,@RequestParam(required = false) String search) {
        model.addAttribute("books", bookService.getAllBook(search));
        model.addAttribute("search", search);
        return "home";
    }

    @GetMapping("/add")
    public String add() {
        return "addBook";
    }

    @PostMapping("/add")
    public String add(Book book) {
        Book newBook = bookService.save(book);
        if (newBook != null) {
            return "redirect:/books";
        }
        return "addBook";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable int id) {
        boolean result = bookService.deleteById(id);
        if (result) {
            return "redirect:/books";
        }else {
            return "error";
        }
    }

    @GetMapping("/edit/{id}")
    public String edit(Model model,@PathVariable int id) {
        Book book = bookService.findById(id);
        model.addAttribute("book", book);
        return "editBook";
    }

    @PostMapping("edit/{id}")
    public String edit(@PathVariable int id, Book book) {
        Book newBook = bookService.updateById(book,id);
        if (newBook != null) {
            return "redirect:/books";
        }
        return "editBook";
    }
}
