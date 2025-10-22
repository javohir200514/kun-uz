package dasturlash.uz.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "category")
@Getter
@Setter
public class CategoryEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    Integer id;
    @Column(name ="order_number" )
    Integer orderNumber;
    @Column(name = "nameUz")
    String nameUz;
    @Column(name = "nameRu")
    String nameRu;
    @Column(name = "nameEn")
    String nameEn;
    @Column(name = "caegory_key",unique = true)
    String categoryKey;
}
