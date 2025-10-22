package dasturlash.uz.service;


import dasturlash.uz.dto.RegionDTO;
import dasturlash.uz.entity.RegionEntity;
import dasturlash.uz.exp.AppBadException;
import dasturlash.uz.repository.RegionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class RegionService {
    @Autowired
    private RegionRepository regionRepository;

    public RegionDTO create(RegionDTO dto) {
        // checking ...
        boolean exists = regionRepository.existsByRegionKey(dto.getRegionKey().toLowerCase());
        if (exists) {
            throw new AppBadException("Region key exists: " + dto.getRegionKey());
        }
        RegionEntity entity = new RegionEntity();
        entity.setOrderNumber(dto.getOrderNumber());
        entity.setNameUz(dto.getNameUz());
        entity.setNameRu(dto.getNameRu());
        entity.setNameEn(dto.getNameEn());
        entity.setRegionKey(dto.getRegionKey().toLowerCase());
        regionRepository.save(entity);
        dto.setId(entity.getId());
        dto.setCreatedDate(entity.getCreatedDate());
        return dto;
    }

    public Boolean update(RegionDTO dto,Integer id){

        Optional<RegionEntity> optional = regionRepository.getById(id);
        if (optional.isPresent()){

            RegionEntity entity = optional.get();
            entity.setOrderNumber(dto.getOrderNumber());
            entity.setNameUz(dto.getNameUz());
            entity.setNameRu(dto.getNameRu());
            entity.setNameEn(dto.getNameEn());
            entity.setRegionKey(dto.getRegionKey().toLowerCase());
            dto.setId(entity.getId());
            dto.setCreatedDate(entity.getCreatedDate());
            regionRepository.save(entity);
            return true;
        }
        throw new AppBadException("Region key is not exists: " + dto.getRegionKey());
    }

    public void delete(Integer id){
      regionRepository.deleteById(id);
    }

    public List<RegionDTO> getRegionList(){
        List<RegionDTO> list=new ArrayList<>();
        for (RegionEntity regionEntity : regionRepository.findAll()) {

            RegionDTO dto=new RegionDTO();
            dto.setCreatedDate(regionEntity.getCreatedDate());
            dto.setId(regionEntity.getId());
            dto.setOrderNumber(regionEntity.getOrderNumber());
            dto.setNameUz(regionEntity.getNameUz());
            dto.setNameRu(regionEntity.getNameRu());
            dto.setNameEn(regionEntity.getNameEn());
            dto.setRegionKey(regionEntity.getRegionKey());
            list.add(dto);
        }
        return list;
    }


}
