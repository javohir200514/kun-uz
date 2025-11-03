package dasturlash.uz.controller;


import dasturlash.uz.dto.SectionDTO;
import dasturlash.uz.dto.auth.JwtDTO;
import dasturlash.uz.enums.AppLanguageEnum;
import dasturlash.uz.enums.ProfileRoleEnum;
import dasturlash.uz.exp.AppAccesDeniedExseption;
import dasturlash.uz.service.SectionService;
import dasturlash.uz.util.JwtUtil;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RequestMapping("/api/v1/section")
@RestController
public class SectionController {
    @Autowired
    private SectionService sectionService;


    @PostMapping({"/",""})
    public ResponseEntity<SectionDTO> create(@Valid @RequestBody SectionDTO dto,@RequestHeader("Authorization")String token){
        checkRole(token);
        return ResponseEntity.ok(sectionService.create(dto));
    }


    @PutMapping("{id}")
    public ResponseEntity<Boolean> update(@RequestBody SectionDTO dto, @PathVariable("id") Integer id,@RequestHeader("Authorization")String token){
        checkRole(token);
        return ResponseEntity.ok(sectionService.update(dto,id));
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Boolean> delete(@PathVariable("id")Integer id,@RequestHeader("Authorization")String token){
        checkRole(token);
        return ResponseEntity.ok(sectionService.delete(id));
    }

    @GetMapping("")
    public ResponseEntity<List<SectionDTO>> getAll(@RequestHeader("Authorization")String token){
        checkRole(token);
        return ResponseEntity.ok(sectionService.getAll());
    }

    @GetMapping("/lang")
    public ResponseEntity<List<SectionDTO>> getByLang(@RequestHeader(value = "Accept-Language",defaultValue = "UZ")AppLanguageEnum language){
        return ResponseEntity.ok(sectionService.getByLang(language));
    }

    private static void checkRole(String token){
        final String jwt = token.substring(7).trim();
        JwtDTO jwtDTO= JwtUtil.decode(jwt);
        if(!jwtDTO.getRoles().contains(ProfileRoleEnum.ROLE_ADMIN)){
            throw new AppAccesDeniedExseption("Mazgi you do not have permission");
        }
    }
}
