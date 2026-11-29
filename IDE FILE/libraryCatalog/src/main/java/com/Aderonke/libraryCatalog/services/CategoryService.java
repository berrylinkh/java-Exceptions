package com.Aderonke.libraryCatalog.services;

import com.Aderonke.libraryCatalog.dtos.requests.UpdateCategoryRequest;
import com.Aderonke.libraryCatalog.dtos.responses.CreateCategoryResponse;
import com.Aderonke.libraryCatalog.dtos.responses.FindCategoryResponse;
import com.Aderonke.libraryCatalog.dtos.responses.UpdateCategoryResponse;

import java.util.List;
import java.util.UUID;

public interface CategoryService {

    CreateCategoryResponse createCategory(String categoryName);

//    FindCategoryResponse findById(UUID id);
//
//
//    List<FindCategoryResponse> findByCategoryName(String genre);
//
//    List<FindCategoryResponse> findAll();
//
//    void deleteById(UUID id);
}