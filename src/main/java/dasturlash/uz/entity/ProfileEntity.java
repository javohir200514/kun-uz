package dasturlash.uz.entity;

import dasturlash.uz.enums.ProfileStatusEnum;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Table(name = "profile")
public class ProfileEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "surname", nullable = false)
    private String surname;

    @Column(name = "username", nullable = false)
    private String username;// login,email,phone

    @Column(name = "password", nullable = false)
    private String password; //

    @Column(name = "status")
    @Enumerated(EnumType.STRING)
    private ProfileStatusEnum status;


    @Column(name = "visible", nullable = false)
    private Boolean visible = true;

    @CreationTimestamp
    @Column(name = "created_date")
    private LocalDateTime createdDate;

    @Column(name = "jwt")
    private String jwt;

//    @OneToMany(mappedBy = "profile")
//    private List<ProfileRoleEntity> roleList;
}

