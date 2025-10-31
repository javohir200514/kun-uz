package dasturlash.uz.service;


import dasturlash.uz.dto.CustomFilterResultDTO;
import dasturlash.uz.dto.ProfileDTO;
import dasturlash.uz.dto.ProfileFilterDTO;
import dasturlash.uz.dto.ProfileUpdateDTO;
import dasturlash.uz.entity.ProfileEntity;
import dasturlash.uz.enums.ProfileRoleEnum;
import dasturlash.uz.enums.ProfileStatusEnum;
import dasturlash.uz.exp.AppBadException;
import dasturlash.uz.repository.CustomProfileRepository;
import dasturlash.uz.repository.ProfileRepository;
import dasturlash.uz.util.MapperUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ProfileService {
    @Autowired
    private ProfileRepository profileRepository;
    @Autowired
    private BCryptPasswordEncoder bCryptPasswordEncoder;
    @Autowired
    private ProfileRoleService profileRoleService;
    @Autowired
    private CustomProfileRepository customProfileRepository;


    public ProfileDTO create(ProfileDTO dto){

        Optional<ProfileEntity> optional = profileRepository.findByUsernameAndVisibleTrue(dto.getUsername());
        if (optional.isPresent()){
            throw new AppBadException("User exists");
        }

        ProfileEntity entity=new ProfileEntity();
        entity.setName(dto.getName());
        entity.setStatus(dto.getStatus());
        entity.setPassword(bCryptPasswordEncoder.encode(dto.getPassword()));
        entity.setVisible(Boolean.TRUE);
        entity.setUsername(dto.getUsername());
        entity.setSurname(dto.getSurname());
        profileRepository.save(entity);
        profileRoleService.create(entity.getId(),dto.getRoleList());
        dto.setId(entity.getId());
        dto.setCreatedDate(entity.getCreatedDate());
        return dto;
    }

    public ProfileDTO getById(Integer id){

        Optional<ProfileEntity> optional= profileRepository.getById(id);

        if (optional.isPresent()){

            ProfileEntity entity = optional.get();
            ProfileDTO dto=new ProfileDTO();
            dto.setStatus(entity.getStatus());
            dto.setName(entity.getName());
            dto.setSurname(entity.getSurname());
            dto.setUsername(entity.getUsername());
            dto.setVisible(entity.getVisible());
            dto.setCreatedDate(entity.getCreatedDate());
            dto.setId(entity.getId());
            dto.setRoleList(profileRoleService.getByProfileId(id));

            return dto;
        }

        throw new AppBadException("User not found by id");

    }


    public ProfileDTO update(Integer id, ProfileUpdateDTO dto){
        Optional<ProfileEntity> optional = profileRepository.findByIdAndVisibleIsTrue(id);
        if (optional.isEmpty()){
            throw new AppBadException("User not found");
        }
        Optional<ProfileEntity> optional1 = profileRepository.findByUsernameAndVisibleTrue(dto.getUsername());

        if (optional1.isPresent()&&!optional1.get().getId().equals(id)){
            throw new AppBadException("Username exists");
        }

        ProfileEntity entity = optional.get();

        entity.setSurname(dto.getSurname());
        entity.setName(dto.getName());
        entity.setUsername(dto.getUsername());
        profileRepository.save(entity);

        profileRoleService.merge(entity.getId(),dto.getRoleList());
        ProfileDTO resultDTo = new ProfileDTO();
        resultDTo.setId(entity.getId());
        resultDTo.setName(entity.getName());
        resultDTo.setSurname(entity.getSurname());
        resultDTo.setUsername(entity.getUsername());
        resultDTo.setCreatedDate(entity.getCreatedDate());
        resultDTo.setRoleList(dto.getRoleList());
        return resultDTo;

    }

    public PageImpl<ProfileDTO> pagenation(int page,int size){
        Pageable pageable = PageRequest.of(page, size, Sort.by("created_date").descending());

        Page<ProfileEntity> pages = profileRepository.findAllWithRoles(pageable);
        List<ProfileDTO> dtoList=new ArrayList<>();
        for (ProfileEntity entity : pages.getContent()) {
            ProfileDTO dto = new ProfileDTO();
            dto.setId(entity.getId());
            dto.setName(entity.getName());
            dto.setSurname(entity.getSurname());
            dto.setUsername(entity.getUsername());
            dto.setCreatedDate(entity.getCreatedDate());
            dtoList.add(dto);
        }
        return new PageImpl<>(dtoList,pageable,pages.getTotalElements());
    }



    public PageImpl<ProfileDTO> filter(ProfileFilterDTO filter,int page,int size){

        CustomFilterResultDTO<Object[]> filter1 = customProfileRepository.filter(filter, page, size);

        List<ProfileDTO> list=new ArrayList<>();

        for (Object[] mapper: filter1.getContent()) {
            ProfileDTO dto = new ProfileDTO();
            dto.setId((Integer) mapper[0]);
            dto.setName((String) mapper[1]);
            dto.setSurname((String) mapper[2]);
            dto.setUsername((String) mapper[3]);
            if (mapper[4] != null) {
                dto.setStatus(ProfileStatusEnum.valueOf((String) mapper[4]));
            }
            dto.setCreatedDate(MapperUtil.localDateTime(mapper[5]));
            dto.setRoleList(ProfileRoleEnum.values((String[]) mapper[6]));

            list.add(dto);
        }

        return new PageImpl<>(list,PageRequest.of(page,size),filter1.totalElements);

    }

    public Boolean delete(Integer id){

        return profileRepository.deleteByIdVisibleFalse(id);

    }

    public void setStatusByUsername(ProfileStatusEnum status, String username) {
        profileRepository.setStatusByUsername(status, username);
    }

}
