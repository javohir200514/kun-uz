package dasturlash.uz.repository;

import dasturlash.uz.entity.RegionEntity;
import dasturlash.uz.mapper.RegionMapper;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;


@Repository
public interface RegionRepository extends CrudRepository<RegionEntity,Integer> {

    boolean existsByRegionKey(String key);

    Optional<RegionEntity> getById(Integer id);

    @Query(value = "SELECT c.id AS id, " +
            "CASE :lang " +
            "   WHEN 'UZ' THEN c.name_uz " +
            "   WHEN 'RU' THEN c.name_ru " +
            "   WHEN 'EN' THEN c.name_en " +
            "END AS name, " +
            "c.order_number AS orderNumber, " +
            "c.region_key AS regionKey " +
            "FROM region c " +
            "WHERE c.visible = true order by order_number asc", nativeQuery = true)
    List<RegionMapper> getByLangNative(@Param("lang") String lang);

    @Transactional
    @Modifying
    @Query("update RegionEntity set visible = false where id = ?1")
    int updateVisibleById(Integer id);

}
