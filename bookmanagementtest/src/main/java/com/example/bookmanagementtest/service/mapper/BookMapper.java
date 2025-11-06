package com.example.bookmanagementtest.service.mapper;

import com.example.bookmanagementtest.domain.Author;
import com.example.bookmanagementtest.domain.Book;
import com.example.bookmanagementtest.domain.Publisher;
import com.example.bookmanagementtest.service.dto.BookDTO;
import org.mapstruct.*;

import java.util.Set;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring")
public interface BookMapper {
    
    @Mapping(source = "publisher.id", target = "publisherId")
    @Mapping(source = "authors", target = "authorIds")
    BookDTO toDto(Book book);

    @Mapping(source = "publisherId", target = "publisher")
    @Mapping(source = "authorIds", target = "authors")
    Book toEntity(BookDTO dto);

    default Set<Long> mapAuthorsToIds(Set<Author> authors) {
        if (authors == null) {
            return null;
        }
        return authors.stream()
                .map(Author::getId)
                .collect(Collectors.toSet());
    }

    default Set<Author> mapIdsToAuthors(Set<Long> authorIds) {
        if (authorIds == null) {
            return null;
        }
        return authorIds.stream()
                .map(id -> {
                    Author author = new Author();
                    author.setId(id);
                    return author;
                })
                .collect(Collectors.toSet());
    }

    default Publisher mapIdToPublisher(Long publisherId) {
        if (publisherId == null) {
            return null;
        }
        Publisher publisher = new Publisher();
        publisher.setId(publisherId);
        return publisher;
    }

    default Long mapPublisherToId(Publisher publisher) {
        if (publisher == null) {
            return null;
        }
        return publisher.getId();
    }
}
