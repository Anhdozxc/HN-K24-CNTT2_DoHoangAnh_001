package com.hackathon.hackathon.model;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

// Model Book
public class Book {

    private Long id;

    @NotBlank(message = "Tieu de khong duoc de trong")
    @Size(min = 3, max = 100, message = "Tieu de tu 3 den 100 ky tu")
    private String title;

    @NotBlank(message = "Tac gia khong duoc de trong")
    private String author;

    @Min(value = 0, message = "So luong phai >= 0")
    private Integer quantity;

    private String coverImage;

    public Book() {}

    public Book(Long id, String title, String author, Integer quantity, String coverImage) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.quantity = quantity;
        this.coverImage = coverImage;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }

    public Integer getQuantity() { return quantity; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }

    public String getCoverImage() { return coverImage; }
    public void setCoverImage(String coverImage) { this.coverImage = coverImage; }
}