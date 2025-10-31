package dasturlash.uz.entity;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.CurrentTimestamp;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@Table(name = "section")
public class SectionEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column(name = "order_number")
    Integer orderNumber;
    @Column(name = "name_uz")
    String nameUz;
    @Column(name = "name_ru")
    String nameRu;
    @Column(name = "name_eng")
    String nameEng;
    @Column(name = "key")
    String key;
    @Column(name = "created_date")
    @CreationTimestamp
    LocalDateTime createdDate;
    @Column(name = "visible")
    Boolean visible=true;
    @Column(name = "name")
    private String name;
}
