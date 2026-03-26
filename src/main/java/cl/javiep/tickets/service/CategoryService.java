package cl.javiep.tickets.service;

import cl.javiep.tickets.model.Category;
import cl.javiep.tickets.repository.CategoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryService {
    //Atributo
    private CategoryRepository repository;
    //Inyección de dependecias
    public CategoryService(CategoryRepository repository) {
        this.repository = repository;
    }
    public List<Category> getCategories(){
        return this.repository.getAll();
    }
    public Category create(Category category){
        return this.repository.save(category);
    }


}
