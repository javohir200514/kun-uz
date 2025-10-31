package dasturlash.uz.dto;


import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CategoryDTO {
    Integer order_number;
    String nameUz;
    String nameRu;
    String nameEn;
    String categoryKey;
    String name;
    Boolean visible;
}
