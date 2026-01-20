package in.codingage.blooms.service;

import in.codingage.blooms.models.SubCategory;
import in.codingage.blooms.repository.SubCategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class SubCategoryService {
    @Autowired
    private SubCategoryRepository subCategoryRepository;
     //create

    public SubCategory createSubCategory(SubCategory subCategory){
        return  subCategoryRepository.save(subCategory);
    }

    //get By category id
    public List<SubCategory> getSubCategoriesByCategory(String categoryId){
        return subCategoryRepository.findByCategoryId(categoryId);
    }

    //delete
    public boolean deleteSubCategory(String id){
        if(subCategoryRepository.existsById(id)){
            subCategoryRepository.deleteById(id);
            return true;
        }
        return false;
    }
    //getAll
    public List<SubCategory> getAll(){
        return subCategoryRepository.findAll();
    }
}
