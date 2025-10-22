package dasturlash.uz.controller;

import dasturlash.uz.dto.CategoryDTO;
import dasturlash.uz.dto.RegionDTO;
import dasturlash.uz.service.CategoryService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

public class CategoryController {
    @Autowired
    private CategoryService categoryService;

    @PostMapping({"", "/"}) //   localhost:8080/api/v1/region
    public ResponseEntity<CategoryDTO> create(@Valid @RequestBody CategoryDTO dto) {
        return ResponseEntity.ok(categoryService.create(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Boolean> update(@RequestBody CategoryDTO dto, @PathVariable("id") Integer id){
        return ResponseEntity.ok(categoryService.update(dto,id));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> getById(@PathVariable("id") Integer id){
        categoryService.delete(id);
        return ResponseEntity.ok().build();
    }

    @GetMapping("")
    public ResponseEntity<List<CategoryDTO>> getList(){
        return ResponseEntity.ok(categoryService.getRegionList());
    }
}
