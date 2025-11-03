package dasturlash.uz.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import dasturlash.uz.enums.ProfileRoleEnum;
import dasturlash.uz.enums.ProfileStatusEnum;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.List;


@Getter
@Setter
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ProfileDTO {

    private Integer id;
    private String name;
    private String surname;
    private String username;
    private String password; //
    private ProfileStatusEnum status;
    private Boolean visible = true;
    private LocalDateTime createdDate;
    private List<ProfileRoleEnum> roleList;
    private String verificationToken;
    private LocalDateTime tokenExpireDate;
    private String jwt;

}
