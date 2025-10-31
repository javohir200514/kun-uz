package dasturlash.uz.repository;

import dasturlash.uz.dto.ProfileDTO;
import dasturlash.uz.entity.ProfileEntity;
import dasturlash.uz.enums.ProfileRoleEnum;
import dasturlash.uz.enums.ProfileStatusEnum;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;


@Repository
public interface ProfileRepository extends CrudRepository<ProfileEntity,Integer> {

    Optional<ProfileEntity> findByUsernameAndVisibleTrue(String username);

    Optional<ProfileEntity> findByUsernameAndVisibleIsTrue(String username);
    Optional<ProfileEntity> findByIdAndVisibleIsTrue(Integer id);

    @Transactional
    @Modifying
    @Query("update ProfileEntity set status =?1 where username =?2")
    void setStatusByUsername(ProfileStatusEnum status, String username);

    Optional<ProfileEntity> getById(Integer id);

//    @EntityGraph(attributePaths = {"roleList"})
    @Query("FROM ProfileEntity p WHERE p.visible = true")
    Page<ProfileEntity> findAllWithRoles(Pageable pageable);

    @Transactional
    @Modifying
    @Query(value = "update profile set visible=false where id=:id",nativeQuery = true)
    Boolean deleteByIdVisibleFalse(Integer id);



}
