package com.Aderonke.libraryCatalog.utils;

import com.Aderonke.libraryCatalog.data.repositories.CategoryRepository;
import com.Aderonke.libraryCatalog.dtos.requests.CreateBookRequest;
import com.Aderonke.libraryCatalog.dtos.requests.UpdateCategoryRequest;
import com.Aderonke.libraryCatalog.exceptions.AuthorException;
import com.Aderonke.libraryCatalog.exceptions.BookException;
import com.Aderonke.libraryCatalog.exceptions.CategoryException;

import java.util.UUID;


public class Validator {
    public static void validate(CreateBookRequest request){
        if(request.getTitle() == null || request.getTitle().isEmpty()){
            throw new BookException("Title cannot be empty");
        }
        if (request.getYear() == null || request.getYear() <= 0){
            throw new BookException("Year cannot be negative or zero");
        }
        if(request.getAuthorId() == null ){
            throw new BookException("Author Id cannot be empty");
        }

    }
    public static void validate(String name){
        if(name==null || name.isEmpty()){
            throw new AuthorException("Author name cannot be empty");
        }
    }

    public static void validate(UpdateCategoryRequest request){

        if(request.getId()==null){
            throw new CategoryException("Category id cannot be empty");
        }
        if(request.getCategoryName() == null || request.getCategoryName().isBlank()){
            throw new CategoryException("Category name cannot be empty");
        }
        if(request.getGenre() ==null || request.getGenre().isEmpty()){
            throw new CategoryException("Genre can not be empty");
        }
    }
}
