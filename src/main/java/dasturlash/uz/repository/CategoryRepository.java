package dasturlash.uz.repository;

import com.fasterxml.jackson.databind.deser.impl.CreatorCandidate;
import dasturlash.uz.entity.CategoryEntity;

import dasturlash.uz.mapper.CategoryMapper;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;


@Repository
public interface CategoryRepository extends CrudRepository<CategoryEntity,Integer> {
    Boolean existsByCategoryKey(String key);

    Optional<CategoryEntity> getById(Integer id);

    @Query(value = """
    SELECT
        c.id AS id,
        c.category_key AS categoryKey,
        CASE
            WHEN :lang = 'UZ' THEN c.name_uz
            WHEN :lang = 'RU' THEN c.name_ru
            WHEN :lang = 'ENG' THEN c.name_eng
            ELSE c.name_uz
        END AS name,
        c.order_number AS orderNumber
    FROM category c
    WHERE c.visible = TRUE
    ORDER BY c.order_number ASC
    """, nativeQuery = true)
    List<CategoryMapper> getByLang(@Param("lang") String lang);

    @Transactional
    @Modifying
    @Query(value = "update CategoryEntity set visible=false where id=?1")
    int updateVisibleById(Integer id);

}
