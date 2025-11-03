package dasturlash.uz.controller;

import dasturlash.uz.dto.CategoryDTO;
import dasturlash.uz.dto.RegionDTO;
import dasturlash.uz.dto.auth.JwtDTO;
import dasturlash.uz.enums.AppLanguageEnum;
import dasturlash.uz.enums.ProfileRoleEnum;
import dasturlash.uz.exp.AppAccesDeniedExseption;
import dasturlash.uz.service.CategoryService;
import dasturlash.uz.util.JwtUtil;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/category")
public class CategoryController {
    @Autowired
    private CategoryService categoryService;

    @PostMapping({"", "/"}) //   localhost:8080/api/v1/region
    public ResponseEntity<CategoryDTO> create(@Valid @RequestBody CategoryDTO dto,@RequestHeader("Authorization")String token) {
        checkRole(token);
        return ResponseEntity.ok(categoryService.create(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Boolean> update(@RequestBody CategoryDTO dto, @PathVariable("id") Integer id,@RequestHeader("Authorization")String token){
        checkRole(token);
        return ResponseEntity.ok(categoryService.update(dto,id));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Boolean> getById(@PathVariable("id") Integer id,@RequestHeader("Authorization")String token){
        checkRole(token);
        return ResponseEntity.ok(categoryService.delete(id));

    }

    @GetMapping("")
    public ResponseEntity<List<CategoryDTO>> getList(@RequestHeader("Authorization")String token){
        checkRole(token);
        return ResponseEntity.ok(categoryService.getRegionList());
    }


    @GetMapping("/lang")
    public ResponseEntity<List<CategoryDTO>> getByLang(@RequestHeader(name = "Accept-Language",defaultValue = "UZ")AppLanguageEnum language){
        return ResponseEntity.ok(categoryService.getByLang(language));
    }

    private static void checkRole(String token){
        String jwt=token.substring(7).trim();

        JwtDTO decode = JwtUtil.decode(jwt);
        if(!decode.getRoles().contains(ProfileRoleEnum.ROLE_ADMIN)){
            throw new AppAccesDeniedExseption("Mazgi you do not have permission");
        }
    }
}


