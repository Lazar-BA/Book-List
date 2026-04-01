package net.vujovic.Book_List.repository;

import net.vujovic.Book_List.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepo extends JpaRepository<Book, Long> {
}
