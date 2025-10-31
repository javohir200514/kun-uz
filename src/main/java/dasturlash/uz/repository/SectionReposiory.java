package dasturlash.uz.repository;

import dasturlash.uz.entity.SectionEntity;
import dasturlash.uz.enums.AppLanguageEnum;
import dasturlash.uz.mapper.SectionMapper;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;


@Repository
public interface SectionReposiory extends CrudRepository<SectionEntity,Integer> {

    Boolean existsByKey(String key);

    Optional<SectionEntity> getById(Integer  id);

    @Transactional
    @Modifying
    @Query(value = "update SectionEntity set visible=false where id=?1")
    int updateVisibleById(Integer id);

    @Query(value = """
        select
            c.id as id,
            case
                when :lang = 'UZ' then c.name_uz
                when :lang = 'RU' then c.name_ru
                when :lang = 'ENG' then c.name_eng
            end as name,
            c.key as section_key
        from section c
        where c.visible = true
        order by c.order_number asc
        """, nativeQuery = true)
    List<SectionMapper> getByLang(@Param("lang") String lang);

}
