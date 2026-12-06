package com.learn.bookmarker_api.domain;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface BookmarkRepository extends JpaRepository<Bookmark, Long> {

    @Query("""
        select new com.learn.bookmarker_api.domain.BookmarkDTO(
            b.id, b.title, b.url, b.createdAt
        )
        from Bookmark b
        """)
    Page<BookmarkDTO> findBy(Pageable pageable);

    @Query("""
        select new com.learn.bookmarker_api.domain.BookmarkDTO(
            b.id, b.title, b.url, b.createdAt
        )
        from Bookmark b
        where lower(b.title) like lower(concat('%', :query, '%'))
        """)
    Page<BookmarkDTO> searchBookmarks(
            @Param("query") String query, Pageable pageable);
}