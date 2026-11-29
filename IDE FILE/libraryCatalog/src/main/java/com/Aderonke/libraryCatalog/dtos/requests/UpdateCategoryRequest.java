package com.Aderonke.libraryCatalog.dtos.requests;

import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Setter
@Getter
public class UpdateCategoryRequest {

    private UUID id;
    private String categoryName;
    private String genre;
}
