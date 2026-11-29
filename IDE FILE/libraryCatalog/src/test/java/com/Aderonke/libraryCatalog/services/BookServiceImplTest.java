package com.Aderonke.libraryCatalog.services;

import com.Aderonke.libraryCatalog.data.models.Author;
import com.Aderonke.libraryCatalog.data.models.Book;
import com.Aderonke.libraryCatalog.data.models.Category;
import com.Aderonke.libraryCatalog.data.repositories.AuthorRepository;
import com.Aderonke.libraryCatalog.data.repositories.BookRepository;
import com.Aderonke.libraryCatalog.data.repositories.CategoryRepository;
import com.Aderonke.libraryCatalog.dtos.requests.CreateBookRequest;
import com.Aderonke.libraryCatalog.dtos.responses.BookResponse;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
public class BookServiceImplTest {
    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private BookService bookService;

    @Autowired
    private AuthorRepository authorRepository;

    @Autowired
    private AuthorService authorService;

    @Autowired
    private CategoryRepository categoryRepository;

    @Autowired
    private CategoryService categoryService;


    @Test
    public void testCreateBook() {
        String name = "Aderonke Adeniyi";
        authorService.createAuthor(name);
        Author author = authorRepository.findByName(name).get();

        String categoryName = "Horror";
        categoryService.createCategory(categoryName);
        Category category = categoryRepository.findBycategoryName("HORROR").orElseThrow();

        CreateBookRequest request = new CreateBookRequest();
        request.setTitle("Psychology of The Mind");
        request.setYear(2018);
        request.setAuthorId(author.getId());
        request.setCategoryId(category.getId());

        BookResponse response = bookService.createBook(request);
        Book book = bookRepository.findByTitle(request.getTitle()).get();
        assertEquals(response.getId(), book.getId());
        assertEquals(response.getTitle(), book.getTitle());
        assertEquals(response.getCategory().getId(), book.getCategory().getId());
        assertEquals(response.getAuthor().getId(), book.getAuthor().getId());
        assertEquals(response.getCategory().getCategoryName(), book.getCategory().getCategoryName());
    }

   /* @Test
    public void testCreateBookWithNullValue() {
        CreateBookRequest request = new CreateBookRequest();
        request.setTitle(null);
        assertThrows(BookException.class, () -> bookService.createBook(request));
    }

    @Test
    public void testCreateBookWithEmptyValue() {
        CreateBookRequest request = new CreateBookRequest();
        request.setTitle("");
        assertThrows(BookException.class, () -> bookService.createBook(request));
    }

    @Test
    public void testCreateBookWhenBookExists() {
        String name = "Aderonke Adeniyi";
        authorService.createAuthor(name);
        Author author = authorRepository.findByName(name).get();

        CreateBookRequest request = new CreateBookRequest();
        request.setTitle("Psychology of The Mind");
        request.setYear(2018);
        request.setAuthorId(author.getId());

        bookService.createBook(request);
        assertThrows(BookException.class, () -> bookService.createBook(request));
    }

    @Test
    public void testCreateBookWithEmptyTitle() {
        String name = "Aderonke Adeniyi";
        authorService.createAuthor(name);
        Author author = authorRepository.findByName(name).get();

        CreateBookRequest request = new CreateBookRequest();
        request.setTitle(" ");
        request.setAuthorId(author.getId());
        request.setYear(2018);

        bookService.createBook(request);
        assertThrows(BookException.class, () -> bookService.createBook(request));
    }

    @Test
    public void testCreateBookWithoutAuthor() {
        CreateBookRequest request = new CreateBookRequest();
        request.setTitle("No Excuse");
        request.setYear(2018);

        BookException exception = assertThrows(BookException.class, () -> bookService.createBook(request));
        assertEquals("Author Id cannot be empty", exception.getMessage());
    }

    @Test
    public void testThatBookCannotBeCreatedWithoutAuthorId() {
        CreateBookRequest request = new CreateBookRequest();
        request.setTitle("Psychology of The Mind");
        request.setYear(2018);

        BookException exception = assertThrows(BookException.class,
                () -> bookService.createBook(request));
        assertEquals("Author Id cannot be empty", exception.getMessage());
    }*/
}




