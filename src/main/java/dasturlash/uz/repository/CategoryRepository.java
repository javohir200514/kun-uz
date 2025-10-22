package dasturlash.uz.repository;

import dasturlash.uz.entity.CategoryEntity;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;


@Repository
public interface CategoryRepository extends CrudRepository<CategoryEntity,Integer> {
    Boolean existsByCategoryKey(String key);

    Optional<CategoryEntity> getById(Integer id);
}
