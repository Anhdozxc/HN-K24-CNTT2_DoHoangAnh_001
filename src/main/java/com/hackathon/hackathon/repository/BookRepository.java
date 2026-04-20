package com.hackathon.hackathon.repository;

import com.hackathon.hackathon.model.Book;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

// Luu du lieu tam trong bo nho
@Repository
public class BookRepository {

    private List<Book> list = new ArrayList<>();
    private Long idCounter = 1L;

    public List<Book> findAll() {
        return list;
    }

    public void save(Book book) {
        book.setId(idCounter++);
        list.add(book);
    }

    public Book findById(Long id) {
        for (Book b : list) {
            if (b.getId().equals(id)) return b;
        }
        return null;
    }

    public void update(Book book) {
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getId().equals(book.getId())) {
                list.set(i, book);
                break;
            }
        }
    }

    public void delete(Long id) {
        list.removeIf(b -> b.getId().equals(id));
    }

    // Tim kiem khong phan biet hoa thuong
    public List<Book> search(String keyword) {
        List<Book> result = new ArrayList<>();
        for (Book b : list) {
            if (b.getTitle().toLowerCase().contains(keyword.toLowerCase())) {
                result.add(b);
            }
        }
        return result;
    }
}