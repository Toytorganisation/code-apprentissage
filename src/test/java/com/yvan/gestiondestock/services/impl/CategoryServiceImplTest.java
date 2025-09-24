package com.yvan.gestiondestock.services.impl;

import com.yvan.gestiondestock.dto.CategoryDto;
import com.yvan.gestiondestock.exception.EntityNotFoundException;
import com.yvan.gestiondestock.exception.ErrorCodes;
import com.yvan.gestiondestock.exception.InvalidEntityException;
import com.yvan.gestiondestock.services.CategoryService;
import org.junit.Test;
import org.junit.jupiter.api.Assertions;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import static org.junit.jupiter.api.Assertions.*;

@RunWith(SpringRunner.class)
@SpringBootTest
public class CategoryServiceImplTest {

    @Autowired
    private CategoryService service;

    @Test
    public void shouldSaveCategoryWithSuccess(){
       CategoryDto expectedCategory= CategoryDto.builder()
                .code("Cat test")
                .designation("Designation test")
                .idEntreprise(1)
                .build();

        CategoryDto saveCategory = service.save(expectedCategory);

        assertNotNull(saveCategory);
        assertNotNull(saveCategory.getId());
        Assertions.assertEquals(expectedCategory.getCode(), saveCategory.getCode());
        Assertions.assertEquals(expectedCategory.getDesignation(), saveCategory.getDesignation());
        Assertions.assertEquals(expectedCategory.getIdEntreprise(), saveCategory.getIdEntreprise());

    }

    @Test
    public void shouldUpdateCategoryWithSuccess(){
        CategoryDto expectedCategory= CategoryDto.builder()
                .code("Cat test")
                .designation("Designation test")
                .idEntreprise(1)
                .build();

        CategoryDto saveCategory = service.save(expectedCategory);

        CategoryDto categoryToUpdate = saveCategory;
        categoryToUpdate.setCode("Cat update");

        saveCategory = service.save(categoryToUpdate);

        assertNotNull(categoryToUpdate);
        assertNotNull(categoryToUpdate.getId());
        Assertions.assertEquals(categoryToUpdate.getCode(), saveCategory.getCode());
        Assertions.assertEquals(categoryToUpdate.getDesignation(), saveCategory.getDesignation());
        Assertions.assertEquals(categoryToUpdate.getIdEntreprise(), saveCategory.getIdEntreprise());

    }

    @Test
    public void shouldThrowInvalidEntityException(){
        CategoryDto expectedCategory= CategoryDto.builder().build();

      InvalidEntityException expectedException = assertThrows(InvalidEntityException.class, () -> service.save(expectedCategory));

      assertEquals(ErrorCodes.CATEGORY_NOT_VALID, expectedException.getErrorCode());
      assertEquals(1, expectedException.getErrors().size());
      assertEquals("Veuillez renseigner le code de la categorie", expectedException.getErrors().get(0));

    }

    @Test
    public void shouldThrowEntityNotFoundException(){

        EntityNotFoundException expectedException = assertThrows(EntityNotFoundException.class, () -> service.findById(0));

        assertEquals(ErrorCodes.CATEGORY_NOT_FOUND, expectedException.getErrorCode());
        assertEquals( "Aucune category avec l'ID = 0 n' ete trouve dans la BDD", expectedException.getMessage());
    }

    @Test(expected = EntityNotFoundException.class)
    public void shouldThrowEntityNotFoundException2(){
service.findById(0);
    }

}