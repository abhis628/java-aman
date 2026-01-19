package in.codingage.blooms.repository;

import in.codingage.blooms.models.Category;
import in.codingage.blooms.models.SubCategory;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SubCategoryRepository extends MongoRepository<SubCategory,String> {
}
