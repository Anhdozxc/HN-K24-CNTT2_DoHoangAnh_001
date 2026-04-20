package com.hackathon.hackathon.controller;

import com.hackathon.hackathon.model.Book;
import com.hackathon.hackathon.repository.BookRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.List;

// Controller xu ly Book
@Controller
public class BookController {

    @Autowired
    private BookRepository repo;

    private String uploadDir = "D:/upload/";

    // Hien thi danh sach + tim kiem
    @GetMapping("/")
    public String list(Model model, @RequestParam(required = false) String keyword) {

        List<Book> books;

        if (keyword != null && !keyword.isEmpty()) {
            books = repo.search(keyword);
        } else {
            books = repo.findAll();
        }

        model.addAttribute("books", books);
        model.addAttribute("keyword", keyword);

        return "list";
    }

    // Form them
    @GetMapping("/add")
    public String addForm(Model model) {
        model.addAttribute("book", new Book());
        return "form";
    }

    // Luu them
    @PostMapping("/save")
    public String save(@Valid @ModelAttribute("book") Book book,
                       BindingResult result,
                       @RequestParam("file") MultipartFile file) {

        if (result.hasErrors()) {
            return "form";
        }

        // upload file
        if (!file.isEmpty()) {
            try {
                String fileName = file.getOriginalFilename();
                File saveFile = new File(uploadDir + fileName);
                file.transferTo(saveFile);
                book.setCoverImage(fileName);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        repo.save(book);
        return "redirect:/";
    }

    // Form sua
    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("book", repo.findById(id));
        return "form";
    }

    // Update
    @PostMapping("/update")
    public String update(@Valid @ModelAttribute("book") Book book,
                         BindingResult result,
                         @RequestParam("file") MultipartFile file) {

        if (result.hasErrors()) {
            return "form";
        }

        if (!file.isEmpty()) {
            try {
                String fileName = file.getOriginalFilename();
                File saveFile = new File(uploadDir + fileName);
                file.transferTo(saveFile);
                book.setCoverImage(fileName);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        repo.update(book);
        return "redirect:/";
    }

    // Xoa
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        repo.delete(id);
        return "redirect:/";
    }
}