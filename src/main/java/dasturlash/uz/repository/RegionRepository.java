package dasturlash.uz.repository;

import dasturlash.uz.entity.RegionEntity;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

public interface RegionRepository extends CrudRepository<RegionEntity,Integer> {

    boolean existsByRegionKey(String key);

    Optional<RegionEntity> getById(Integer id);
}
