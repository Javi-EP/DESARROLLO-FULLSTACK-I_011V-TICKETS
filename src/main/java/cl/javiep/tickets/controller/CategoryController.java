package cl.javiep.tickets.controller;

import cl.javiep.tickets.model.Category;
import cl.javiep.tickets.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {
    private CategoryService service;
    //Inyeccion de dependencias
    public CategoryController(CategoryService service){
        this.service = service;
    }
    @GetMapping
    public List<Category> getAllCategories(){
        return ResponseEntity.ok(service.getCategories()).getBody();
    }
    @PostMapping
    public Category create(@RequestBody Category category){
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(category)).getBody();
    }

}
