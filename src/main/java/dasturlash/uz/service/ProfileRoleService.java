package dasturlash.uz.service;

import dasturlash.uz.entity.ProfileRoleEntity;
import dasturlash.uz.enums.ProfileRoleEnum;
import dasturlash.uz.repository.ProfileRoleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class ProfileRoleService {
    @Autowired
    private ProfileRoleRepository profileRoleRepository;
    public void create(Integer profileId, List<ProfileRoleEnum> roleList) {
        for (ProfileRoleEnum roleEnum : roleList) {
            ProfileRoleEntity entity = new ProfileRoleEntity();
            entity.setProfileId(profileId);
            entity.setRole(roleEnum);
            profileRoleRepository.save(entity);
        }
    }

    public List<ProfileRoleEnum> getByProfileId(Integer id) {
        return profileRoleRepository.getRoleListByProfileId(id);
    }

    public void merge(Integer profileId, List<ProfileRoleEnum> newList) {
        List<ProfileRoleEnum> oldList = profileRoleRepository.getRoleListByProfileId(profileId);
        for (ProfileRoleEnum role : newList) {
            if (!oldList.contains(role)) {
                create(profileId, role);
            }
        }
        for (ProfileRoleEnum role : oldList) {
            if (!newList.contains(role)) {
                profileRoleRepository.deleteByIdAndRoleEnum(profileId, role);
            }
        }
    }

    public void create(Integer profileId, ProfileRoleEnum role) {
        ProfileRoleEntity entity = new ProfileRoleEntity();
        entity.setProfileId(profileId);
        entity.setRole(role);
        profileRoleRepository.save(entity);
    }

    public void deleteRolesByProfileId(Integer profileId) {
        profileRoleRepository.deleteByProfileId(profileId);
    }

}
