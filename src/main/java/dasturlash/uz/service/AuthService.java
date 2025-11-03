package dasturlash.uz.service;


import dasturlash.uz.dto.ProfileDTO;
import dasturlash.uz.dto.auth.AuthorizationDTO;
import dasturlash.uz.dto.auth.JwtDTO;
import dasturlash.uz.dto.auth.RegistrationDTO;
import dasturlash.uz.dto.auth.VerificationBySmsDTO;
import dasturlash.uz.entity.ProfileEntity;
import dasturlash.uz.enums.ProfileRoleEnum;
import dasturlash.uz.enums.ProfileStatusEnum;
import dasturlash.uz.exp.AppBadException;
import dasturlash.uz.repository.ProfileRepository;
import dasturlash.uz.util.JwtUtil;
import dasturlash.uz.util.ValidatorUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AuthService {

    @Autowired
    private ProfileRepository profileRepository;
    @Autowired
    private ProfileRoleService profileRoleService;
    @Autowired
    private SmsSenderService smsSenderService;
    @Autowired
    private BCryptPasswordEncoder bCryptPasswordEncoder;
    @Autowired
    private SmsHistoryService smsHistoryService;
    @Autowired
    private ProfileService profileService;
    @Autowired
    private EmailSenderService emailSendingService;



    public String registration(RegistrationDTO dto) { //
        // name = Toshmat, username = mazgi
        // name = Eshmat, username = mazgi
        Optional<ProfileEntity> optional = profileRepository.findByUsernameAndVisibleIsTrue(dto.getUsername());
        if (optional.isPresent()) { //
            ProfileEntity existsProfile = optional.get();
            if (existsProfile.getStatus().equals(ProfileStatusEnum.NOT_ACTIVE)) {
                profileRoleService.deleteRolesByProfileId(existsProfile.getId());
                profileRepository.deleteById(existsProfile.getId()); // delete
            } else {
                throw new AppBadException("Username already exists");
            }
        }
        // create profile
        ProfileEntity profile = new ProfileEntity();
        profile.setName(dto.getName());
        profile.setSurname(dto.getSurname());
        profile.setUsername(dto.getUsername());
        profile.setPassword(bCryptPasswordEncoder.encode(dto.getPassword()));
        profile.setVisible(true);
        profile.setStatus(ProfileStatusEnum.NOT_ACTIVE);
        profileRepository.save(profile);
        // save roles
        profileRoleService.create(profile.getId(), List.of(ProfileRoleEnum.ROLE_USER));
        // send verification code

//        smsSenderService.sendRegistrationSMS(profile.getUsername());
        if (ValidatorUtil.isPhoneNumber(dto.getUsername())) {
            // send verification code
            new Thread(() -> {
                smsSenderService.sendRegistrationSMS(profile.getUsername());
            }).start();
        }else { // email
            new Thread(()->{

                emailSendingService.sendRegistrationEmail2(profile.getUsername(),dto.getName());
            }).start();
        }
        return "Sms code jo'natildi mazgi.";
    }

    public ProfileDTO login(AuthorizationDTO dto) {
        Optional<ProfileEntity> profileOptional = profileRepository.findByUsernameAndVisibleIsTrue(dto.getUsername());
        if (profileOptional.isEmpty()) {
            throw new AppBadException("Username or password wrong");
        }
        ProfileEntity entity = profileOptional.get();
        if (!bCryptPasswordEncoder.matches(dto.getPassword(), entity.getPassword())) {
            throw new AppBadException("Username or password wrong");
        }
        if (!entity.getStatus().equals(ProfileStatusEnum.ACTIVE)) {
            throw new AppBadException("User in wrong status");
        }
        ProfileDTO response = new ProfileDTO();
        response.setId(entity.getId());
        response.setName(entity.getName());
        response.setSurname(entity.getSurname());
        response.setUsername(entity.getUsername());
        response.setRoleList(profileRoleService.getByProfileId(entity.getId()));
        response.setJwt(JwtUtil.encode(entity.getUsername(),response.getRoleList()));
        return response;
    }

    //verificationBySms
    public String verificationBySms(VerificationBySmsDTO dto) {
        if (smsHistoryService.isSmsSendToPhone(dto.getPhoneNumber(), dto.getCode())) {
            profileService.setStatusByUsername(ProfileStatusEnum.ACTIVE, dto.getPhoneNumber());
            return "Verification Success!";
        }
        throw new AppBadException("Wrong sms code");
    }


    public String access(RegistrationDTO dto) {
        emailSendingService.sendRegistrationEmail(dto.getUsername());

        return "seccess";
    }

    public String verificationByEmail(String jwtToken) {
        JwtDTO jwtDTO = JwtUtil.decode(jwtToken);
        profileService.setStatusByUsername(ProfileStatusEnum.ACTIVE, jwtDTO.getUsername());

        return "Verification Success!";
    }

}
