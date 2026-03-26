package cl.javiep.tickets.repository;

import cl.javiep.tickets.model.Category;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class CategoryRepository {
    //Atributos
    private List<Category> categories;
    private Long currentId = 1L;

    public CategoryRepository() {
        categories = new ArrayList<>();
        Category category1 = new Category(currentId++,"Bug","Problema o error que afecta el funcionamiento esperado");
        Category category2 = new Category(currentId++,"Feature","Nueva funcionalidad solicitada por el usuario");
        categories.add(category1);
        categories.add(category2);
    }
    public List<Category> getAll(){
        return categories;
    }
    public Category save(Category newCategory) {
        newCategory.setId(currentId++);
        categories.add(newCategory);
        return newCategory;
    }
}
