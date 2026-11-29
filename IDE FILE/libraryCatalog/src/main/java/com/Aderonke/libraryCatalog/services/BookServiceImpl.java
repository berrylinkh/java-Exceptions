package com.Aderonke.libraryCatalog.services;

import com.Aderonke.libraryCatalog.data.models.Author;
import com.Aderonke.libraryCatalog.data.models.Book;
import com.Aderonke.libraryCatalog.data.models.Category;
import com.Aderonke.libraryCatalog.data.repositories.AuthorRepository;
import com.Aderonke.libraryCatalog.data.repositories.BookRepository;
import com.Aderonke.libraryCatalog.data.repositories.CategoryRepository;
import com.Aderonke.libraryCatalog.dtos.requests.CreateBookRequest;
import com.Aderonke.libraryCatalog.dtos.responses.BookResponse;
import com.Aderonke.libraryCatalog.exceptions.AuthorException;
import com.Aderonke.libraryCatalog.exceptions.BookException;
import com.Aderonke.libraryCatalog.exceptions.CategoryException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

import static com.Aderonke.libraryCatalog.utils.Mapper.map;
import static com.Aderonke.libraryCatalog.utils.Validator.validate;

@Service
public class BookServiceImpl implements BookService {

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private AuthorRepository authorRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    @Override
    public BookResponse createBook(CreateBookRequest request) {
        validate(request);
        if (bookRepository.existsByTitle(request.getTitle())){
            throw new BookException("Book already exists");
        }
        Book book =map(request);
        Author author = authorRepository.findById(request.getAuthorId()).orElseThrow(() -> new AuthorException("Author not found"));
        book.setAuthor(author);
        Category category = categoryRepository.findById(request.getCategoryId()).orElseThrow(() -> new CategoryException("Category not found"));
        book.setCategory(category);
        Book createdBook = bookRepository.save(book);

        return map(createdBook);
    }

    @Override
    public List<BookResponse> getBooks(){

        List<Book> books = bookRepository.findAll();
        List<BookResponse> bookResponses = new ArrayList<>();

        for(Book book : books){
            bookResponses.add(map(book));
        }
        return bookResponses;
    }

    @Override
    public






}
