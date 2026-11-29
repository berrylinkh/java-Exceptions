package com.Aderonke.libraryCatalog.services;

import com.Aderonke.libraryCatalog.data.models.Category;
import com.Aderonke.libraryCatalog.data.repositories.BookRepository;
import com.Aderonke.libraryCatalog.data.repositories.CategoryRepository;
import com.Aderonke.libraryCatalog.dtos.requests.UpdateCategoryRequest;
import com.Aderonke.libraryCatalog.dtos.responses.CreateCategoryResponse;
import com.Aderonke.libraryCatalog.dtos.responses.FindCategoryResponse;
import com.Aderonke.libraryCatalog.dtos.responses.UpdateCategoryResponse;
import com.Aderonke.libraryCatalog.exceptions.CategoryException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Locale;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
public class CategoryServiceImplTest {

    @Autowired
    private CategoryService categoryService;

    @Autowired
    private CategoryRepository categoryRepository;

    @Autowired
    private BookRepository bookRepository;

    @BeforeEach
    public void setUp() {
        bookRepository.deleteAll();
        categoryRepository.deleteAll();
    }

    @Test
    public void testThatCreateCategory() {
        String categoryName = "Romance";
        CreateCategoryResponse response = categoryService.createCategory(categoryName);
        Category category = categoryRepository.findBycategoryName(categoryName.toUpperCase()).orElseThrow();

        assertEquals(category.getCategoryName(), response.getCategoryName());
        assertEquals(category.getId(), response.getId());
    }

    @Test
    public void testThatCreateCategoryWithTheSameNameThrowsException() {
        String categoryName = "Romance";
        categoryService.createCategory(categoryName);
        assertThrows(CategoryException.class, () -> categoryService.createCategory(categoryName));
    }
//
//    @Test
//    public void testFindByIdThrowsExceptionWhenCategoryNotFound() {
//        assertThrows(CategoryException.class, () -> categoryService.findById(UUID.randomUUID()));
//    }
//
//    @Test
//    public void testFindByGenreThrowsExceptionWhenGenreNotFound() {
//        assertThrows(CategoryException.class, () -> categoryService.findByGenre("Science"));
//    }
//
//    @Test
//    public void testFindAllWhenEmptyReturnsEmptyList() {
//        List<FindCategoryResponse> response = categoryService.findAll();
//        assertTrue(response.isEmpty());
//    }

    /*@Test
    public void testCreateCategoryWithNullCategoryNameThrowsException() {
        assertThrows(CategoryException.class, () -> createCategory(null, "Literature"));
    }

    @Test
    public void testCreateCategoryWithNullGenreThrowsException() {
        assertThrows(CategoryException.class, () -> createCategory("Poetry", null));
    }

    @Test
    public void testUpdateCategoryWithNullGenreKeepsOldGenre() {
        CreateCategoryResponse create = createCategory("Poetry", "Literature");

        UpdateCategoryRequest request = new UpdateCategoryRequest();
        request.setId(create.getId());
        request.setCategoryName("Drama");

        UpdateCategoryResponse response = categoryService.updateCategory(request);

        assertEquals("Drama", response.getCategoryName());
        assertEquals("Literature", response.getGenre());
    }

    @Test
    public void testUpdateCategoryWhenNotFoundThrowsException() {
        UpdateCategoryRequest request = new UpdateCategoryRequest();
        request.setId(UUID.randomUUID());
        request.setCategoryName("Drama");

        assertThrows(CategoryException.class, () -> categoryService.updateCategory(request));
    }
}*/
}