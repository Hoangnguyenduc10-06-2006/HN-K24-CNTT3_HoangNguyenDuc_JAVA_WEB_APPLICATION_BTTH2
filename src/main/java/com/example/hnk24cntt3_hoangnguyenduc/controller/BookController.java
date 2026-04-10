package com.example.hnk24cntt3_hoangnguyenduc.controller;

import com.example.hnk24cntt3_hoangnguyenduc.model.Book;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@Controller
public class BookController {

    private List<Book> books = List.of(
            new Book(1, "Java Core", "Nguyen Van A", 250000),
            new Book(2, "Spring MVC", "Tran Van B", 350000),
            new Book(3, "Hibernate", "Le Van C", 400000),
            new Book(4, "SQL", "Pham Van D", 200000)
    );

    @GetMapping({"/","/books"})
    public String list(Model model) {
        model.addAttribute("books", books);
        model.addAttribute("title", "Danh sách sách");
        return "books/list";
    }

    @GetMapping("/books/{id}")
    public String detail(@PathVariable("id") int id, Model model) {
        Book found = books.stream()
                .filter(b -> b.getId() == id)
                .findFirst()
                .orElse(null);

        model.addAttribute("book", found);
        model.addAttribute("title", "Chi tiết sách");
        return "books/detail";
    }
}