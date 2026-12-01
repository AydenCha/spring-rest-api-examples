package com.example.rest;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Service;

// 연습용 서비스: DB 대신 메모리의 Map에 저장합니다.
@Service
public class BookService {
    private final Map<Long, BookDto> store = new LinkedHashMap<>();
    private long sequence = 0;

    public List<BookDto> findAll() { return new ArrayList<>(store.values()); }
    public BookDto findById(Long id) { return store.get(id); }

    public BookDto save(BookCreateDto dto) {
        BookDto book = new BookDto(++sequence, dto.getTitle());
        store.put(book.getId(), book);
        return book;
    }

    public BookDto update(Long id, BookUpdateDto dto) {
        BookDto book = new BookDto(id, dto.getTitle());
        store.put(id, book);
        return book;
    }

    public void delete(Long id) { store.remove(id); }
}
