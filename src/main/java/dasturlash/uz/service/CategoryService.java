package dasturlash.uz.service;


import dasturlash.uz.dto.CategoryDTO;
import dasturlash.uz.entity.CategoryEntity;
import dasturlash.uz.enums.AppLanguageEnum;
import dasturlash.uz.exp.AppBadException;
import dasturlash.uz.mapper.CategoryMapper;
import dasturlash.uz.repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class CategoryService {
    @Autowired
    private CategoryRepository categoryRepository;


    public CategoryDTO create(CategoryDTO dto) {
        // checking ...
        boolean exists = categoryRepository.existsByCategoryKey(dto.getCategoryKey().toLowerCase());
        if (exists) {
            throw new AppBadException("Category key exists: " + dto.getCategoryKey());
        }
        CategoryEntity entity = new CategoryEntity();
        entity.setCategoryKey(dto.getCategoryKey().toLowerCase());
        entity.setNameUz(dto.getNameUz());
        entity.setNameRu(dto.getNameRu());
        entity.setNameEn(dto.getNameEn());
        entity.setVisible(Boolean.TRUE);
        entity.setOrderNumber(dto.getOrder_number());
        categoryRepository.save(entity);
        return dto;
    }

    public Boolean update(CategoryDTO dto,Integer id){

        Optional<CategoryEntity> optional = categoryRepository.getById(id);
        if (optional.isPresent()){
            CategoryEntity entity = new CategoryEntity();
            entity.setCategoryKey(dto.getCategoryKey().toLowerCase());
            entity.setNameUz(dto.getNameUz());
            entity.setNameRu(dto.getNameRu());
            entity.setNameEn(dto.getNameEn());
            entity.setOrderNumber(dto.getOrder_number());
            categoryRepository.save(entity);
            return true;
        }
        throw new AppBadException("Region key is not exists: " + dto.getCategoryKey());
    }

    public Boolean delete(Integer id){
        return categoryRepository.updateVisibleById(id)==1;
    }

    public List<CategoryDTO> getRegionList(){
        List<CategoryDTO> list=new ArrayList<>();
        for (CategoryEntity categoryEntity : categoryRepository.findAll()) {

            CategoryDTO dto=new CategoryDTO();
            dto.setCategoryKey(categoryEntity.getCategoryKey());
            dto.setOrder_number(categoryEntity.getOrderNumber());
            dto.setNameUz(categoryEntity.getNameUz());
            dto.setNameRu(categoryEntity.getNameRu());
            dto.setNameEn(categoryEntity.getNameEn());
            list.add(dto);
        }
        return list;
    }



    public List<CategoryDTO> getByLang(AppLanguageEnum language){
        Iterable<CategoryMapper> iterable=categoryRepository.getByLang(language.name());

        List<CategoryDTO> list=new ArrayList<>();
        for (CategoryMapper categoryMapper : iterable) {
            CategoryDTO dto=new CategoryDTO();
            dto.setOrder_number(categoryMapper.getOrderNumber());
            dto.setCategoryKey(categoryMapper.getCategoryKey());
            dto.setName(categoryMapper.getName());
            list.add(dto);
        }
        return list;
    }

}
