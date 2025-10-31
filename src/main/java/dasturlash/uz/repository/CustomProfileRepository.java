package dasturlash.uz.repository;

import dasturlash.uz.dto.CustomFilterResultDTO;
import dasturlash.uz.dto.ProfileFilterDTO;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Repository
public class CustomProfileRepository  {
    @Autowired
    private EntityManager maneger;

    public CustomFilterResultDTO<Object[]> filter(ProfileFilterDTO filter, int page, int size){
        StringBuilder conditionBuilder=new StringBuilder(" where 1=1 ");
        Map<String,Object> params=new HashMap<>();
        if(filter.getName()!=null){
            conditionBuilder.append(" and lower(s.name) like:name ");
            params.put("name",filter.getName());
        }
        if (filter.getSurname()!=null){

            conditionBuilder.append(" and lower(s.surname) like:name ");
            params.put("surname",filter.getSurname());
        }
        if (filter.getUsername()!=null){
            conditionBuilder.append(" and lower(s.username) like:username ");
            params.put("username",filter.getUsername());
        }
        if (filter.getCreatedDateFrom() != null && filter.getCreatedDateTo() != null) {
            conditionBuilder.append(" and p.created_date between :fromDate  and :toDate ");
            params.put("fromDate", LocalDateTime.of(filter.getCreatedDateFrom(), LocalTime.MIN));
            params.put("toDate", LocalDateTime.of(filter.getCreatedDateTo(), LocalTime.MAX));
        } else if (filter.getCreatedDateFrom() != null) {
            conditionBuilder.append(" and p.created_date >= :fromDate");
            params.put("fromDate", LocalDateTime.of(filter.getCreatedDateFrom(), LocalTime.MIN));
        } else if (filter.getCreatedDateTo() != null) {
            conditionBuilder.append(" and p.created_date <= :toDate ");
            params.put("toDate", LocalDateTime.of(filter.getCreatedDateTo(), LocalTime.MAX));
        }

        StringBuilder selectBuilder = new StringBuilder("Select p.id as id,p.name as name,p.surname as surname," +
                " p.username as username, p.status as status, p.created_date as createdDate," +
                " ARRAY_AGG(pr.roles) AS roles  " +
                " From profile p ");

        selectBuilder.append(" left join profile_role as pr on pr.profile_id = p.id ");

        StringBuilder countBuilder = new StringBuilder("Select count(*) From profile p ");

        selectBuilder.append(conditionBuilder);
        countBuilder.append(conditionBuilder);


        selectBuilder.append(" GROUP BY p.id, p.name, p.surname, p.username, p.status, p.created_date ");
        countBuilder.append(" GROUP BY p.id, p.name, p.surname, p.username, p.status, p.created_date ");


        Query selectQuery = maneger.createNativeQuery(selectBuilder.toString());
        Query countQuery = maneger.createNativeQuery(countBuilder.toString());

        for (Map.Entry<String, Object> entry : params.entrySet()) {
            selectQuery.setParameter(entry.getKey(), entry.getValue());
            countQuery.setParameter(entry.getKey(), entry.getValue());
        }

        selectQuery.setMaxResults(size);
        selectQuery.setFirstResult(page * size);

        List<Object[]> list=selectQuery.getResultList();

        Long singleResult = (Long) countQuery.getSingleResult();


        return new CustomFilterResultDTO<>(list,singleResult);
    }
}
