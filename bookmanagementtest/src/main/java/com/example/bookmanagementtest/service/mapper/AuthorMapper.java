package com.example.bookmanagementtest.service.mapper;

import com.example.bookmanagementtest.domain.Author;
import com.example.bookmanagementtest.domain.Book;
import com.example.bookmanagementtest.service.dto.AuthorDTO;
import org.mapstruct.*;

import java.util.Set;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring")
public interface AuthorMapper {
    
    @Mapping(source = "books", target = "bookIds")
    AuthorDTO toDto(Author author);

    @Mapping(source = "bookIds", target = "books")
    Author toEntity(AuthorDTO dto);

    default Set<Long> mapBooksToIds(Set<Book> books) {
        if (books == null) {
            return null;
        }
        return books.stream()
                .map(Book::getId)
                .collect(Collectors.toSet());
    }

    default Set<Book> mapIdsToBooks(Set<Long> bookIds) {
        if (bookIds == null) {
            return null;
        }
        return bookIds.stream()
                .map(id -> {
                    Book book = new Book();
                    book.setId(id);
                    return book;
                })
                .collect(Collectors.toSet());
    }
}
