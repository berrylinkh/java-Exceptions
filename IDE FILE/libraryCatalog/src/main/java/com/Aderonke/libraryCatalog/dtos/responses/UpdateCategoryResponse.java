package com.Aderonke.libraryCatalog.dtos.responses;

import lombok.Getter;
import lombok.Setter;
import org.hibernate.query.sql.internal.ParameterRecognizerImpl;

import java.util.UUID;

@Setter
@Getter
public class UpdateCategoryResponse {

    private UUID id;
    private String categoryName;
    private String genre;
}
