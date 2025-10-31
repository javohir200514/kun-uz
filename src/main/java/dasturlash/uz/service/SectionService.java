package dasturlash.uz.service;


import dasturlash.uz.dto.SectionDTO;
import dasturlash.uz.entity.SectionEntity;
import dasturlash.uz.enums.AppLanguageEnum;
import dasturlash.uz.exp.AppBadException;
import dasturlash.uz.mapper.SectionMapper;
import dasturlash.uz.repository.SectionReposiory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class SectionService {

    @Autowired
    private SectionReposiory sectionReposiory;


    public SectionDTO create(SectionDTO dto){
        Boolean exists = sectionReposiory.existsByKey(dto.getKey().toLowerCase());
        if(exists){
            throw new AppBadException("Section already exists");
        }
        SectionEntity entity=new SectionEntity();
        entity.setId(dto.getId());
        entity.setOrderNumber(dto.getOrderNumber());
        entity.setKey(dto.getKey());
        entity.setNameUz(dto.getNameUz());
        entity.setNameRu(dto.getNameRu());
        entity.setNameEng(dto.getNameEng());
        entity.setCreatedDate(LocalDateTime.now());

        sectionReposiory.save(entity);
        dto.setId(entity.getId());
        dto.setCreatedDate(entity.getCreatedDate());

        return dto;
    }


    public Boolean update(SectionDTO dto,Integer id){
        Optional<SectionEntity> optional= sectionReposiory.getById(id);

        if(optional.isPresent()){
            SectionEntity entity = optional.get();
            entity.setKey(dto.getKey());
            entity.setNameEng(dto.getNameEng());
            entity.setNameRu(dto.getNameRu());
            entity.setNameUz(dto.getNameUz());
            entity.setOrderNumber(dto.getOrderNumber());
            sectionReposiory.save(entity);

            return true;

        }
        throw new AppBadException("Section not found");
    }

    public boolean delete(Integer id){
        return sectionReposiory.updateVisibleById(id)==1;
    }

    public List<SectionDTO> getAll(){
        List<SectionDTO> dtos=new ArrayList<>();
        for (SectionEntity entity : sectionReposiory.findAll()) {
            SectionDTO dto=new SectionDTO();
            dto.setKey(entity.getKey());
            dto.setNameUz(entity.getNameUz());
            dto.setNameRu(entity.getNameRu());
            dto.setNameEng(entity.getNameEng());
            dto.setCreatedDate(entity.getCreatedDate());
            dto.setId(entity.getId());
            dto.setVisible(entity.getVisible());
            dtos.add(dto);

        }
        return dtos;
    }

    public List<SectionDTO> getByLang(AppLanguageEnum language){
        List<SectionDTO> list=new ArrayList<>();
        for (SectionMapper sectionMapper : sectionReposiory.getByLang(language.name())) {

            SectionDTO dto=new SectionDTO();
            dto.setName(sectionMapper.getName());
            dto.setOrderNumber(sectionMapper.getOrderNumber());
            dto.setKey(sectionMapper.getKey());
            list.add(dto);
        }
        return list;
    }





}
