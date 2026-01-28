package com.library.services;

import com.library.model.Book;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class BookService {

    private  Map<Integer, Book> bookStore = new HashMap<>();

    public Book addBook(Book book) {
        bookStore.put(book.getId(), book);
        return book;
    }

    public Book getBookById(Integer id) {
        Book book = bookStore.get(id);
        if (book == null) {
            throw new NoSuchElementException("Book not found with id: " + id);
        }
        return book;
    }


    public void deleteBook(Integer id) {
        if (!bookStore.containsKey(id)) {
            throw new NoSuchElementException("Book not found with id: " + id);
        }
        bookStore.remove(id);
    }

    public List<Book> getAllBooks() {
        return new ArrayList<>(bookStore.values());
    }
}
