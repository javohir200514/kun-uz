package dasturlash.uz.dto;

import dasturlash.uz.enums.ProfileStatusEnum;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;


@Getter
@Setter
public class ProfileFilterDTO {
    private Integer id;
    private String name;
    private String surname;
    private String username;
    private String password;
    private LocalDate createdDateFrom;
    private LocalDate createdDateTo;
}
