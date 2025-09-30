package com.example.demo.controllers;


import com.example.demo.payloads.ApiResponse;
import com.example.demo.payloads.CategoryDto;
import com.example.demo.services.CategoryService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {

    @Autowired
    private CategoryService categoryService;

    //create
@PostMapping("/")
    public ResponseEntity<CategoryDto> createCategory(@Valid @RequestBody CategoryDto categoryDto){
  CategoryDto categoryCreated =   this.categoryService.createCategory(categoryDto);

  return new ResponseEntity<CategoryDto>(categoryCreated, HttpStatus.CREATED);
}

    //update
    @PutMapping("/{categoryId}")
    public ResponseEntity<CategoryDto> createCategory(@Valid @RequestBody CategoryDto categoryDto, @PathVariable Integer categoryId){
        CategoryDto categoryUpdated =   this.categoryService.updateCategory(categoryDto, categoryId);

        return new ResponseEntity<CategoryDto>(categoryUpdated, HttpStatus.OK);
    }

    //delete
    @DeleteMapping("/{categoryId}")
    public  ResponseEntity<ApiResponse> deleteCategory(@PathVariable Integer categoryId){
        this.categoryService.deleteCategory(categoryId);
        return new ResponseEntity<ApiResponse>(new ApiResponse("Category deleted successfully", true),HttpStatus.OK);

    }




    //get
    @GetMapping("/")
    public  ResponseEntity<List<CategoryDto>> getCategory(){
        List<CategoryDto> categories = this.categoryService.getAllCategories();
        return ResponseEntity.ok(categories);

    }

    @GetMapping("/{categoryId}")
    public  ResponseEntity<CategoryDto> getSingleCategory(@PathVariable Integer categoryId){
        CategoryDto categoryDto = this.categoryService.getCategory(categoryId);
        return new ResponseEntity<CategoryDto>(categoryDto, HttpStatus.OK);

    }

}
