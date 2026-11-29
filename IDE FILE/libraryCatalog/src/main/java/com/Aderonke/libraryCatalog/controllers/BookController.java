package com.Aderonke.libraryCatalog.controllers;

import com.Aderonke.libraryCatalog.dtos.requests.CreateBookRequest;
import com.Aderonke.libraryCatalog.dtos.responses.BookResponse;
import com.Aderonke.libraryCatalog.services.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BookController {

    @Autowired
    private BookService bookService;


    @PostMapping("/create-book")
    public ResponseEntity<BookResponse> createBook(@RequestBody CreateBookRequest createBookRequest) {
        BookResponse response = bookService.createBook(createBookRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

}
