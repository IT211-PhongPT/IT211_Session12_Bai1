package com.example.aopbooks.service;

import com.example.aopbooks.model.Book;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class BookService {

    // ── In-memory store ──────────────────────────────────────────────────────
    private final List<Book> books = new ArrayList<>();
    private final AtomicLong idCounter = new AtomicLong(1);

    // Seed data
    public BookService() {
        books.add(new Book(idCounter.getAndIncrement(), "Clean Code",        "Robert C. Martin", 350_000.0));
        books.add(new Book(idCounter.getAndIncrement(), "Effective Java",    "Joshua Bloch",     420_000.0));
        books.add(new Book(idCounter.getAndIncrement(), "Spring in Action",  "Craig Walls",      480_000.0));
    }

    // ── CRUD ─────────────────────────────────────────────────────────────────

    /** Lấy tất cả sách */
    public List<Book> findAll() {
        return new ArrayList<>(books);
    }

    /** Lấy sách theo ID – trả về Optional */
    public Optional<Book> findById(Long id) {
        return books.stream()
                .filter(b -> b.getId().equals(id))
                .findFirst();
    }

    /** Thêm sách mới (ID tự sinh) */
    public Book save(Book book) {
        book.setId(idCounter.getAndIncrement());
        books.add(book);
        return book;
    }

    /** Cập nhật toàn bộ thông tin sách */
    public Optional<Book> update(Long id, Book updated) {
        return findById(id).map(existing -> {
            existing.setTitle(updated.getTitle());
            existing.setAuthor(updated.getAuthor());
            existing.setPrice(updated.getPrice());
            return existing;
        });
    }

    /** Xóa sách theo ID */
    public boolean delete(Long id) {
        return books.removeIf(b -> b.getId().equals(id));
    }
}
