package in.codingage.blooms.repository;
import in.codingage.blooms.models.Blog;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
@Repository
public interface BlogRepository extends MongoRepository<Blog,String> {
}
