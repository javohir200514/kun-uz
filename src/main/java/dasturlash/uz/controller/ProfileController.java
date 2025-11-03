package dasturlash.uz.controller;


import dasturlash.uz.dto.ProfileDTO;
import dasturlash.uz.dto.ProfileFilterDTO;
import dasturlash.uz.dto.ProfileUpdateDTO;
import dasturlash.uz.dto.auth.JwtDTO;
import dasturlash.uz.enums.ProfileRoleEnum;
import dasturlash.uz.exp.AppAccesDeniedExseption;
import dasturlash.uz.service.ProfileService;
import dasturlash.uz.util.JwtUtil;
import dasturlash.uz.util.PageUtil;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/profile")
public class ProfileController {
    @Autowired
    private ProfileService profileService;

    @PostMapping("")
    public ResponseEntity<ProfileDTO> create(@Valid @RequestBody ProfileDTO dto) {
        return ResponseEntity.ok(profileService.create(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProfileDTO> update(@PathVariable("id") Integer id,
                                             @Valid @RequestBody ProfileUpdateDTO dto,@RequestHeader("Authorization")String token) {
        checkRole(token);// ADMIN
        return ResponseEntity.ok(profileService.update(id, dto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProfileDTO> byId(@PathVariable("id") Integer id,@RequestHeader("Authorization")String token) {
        checkRole(token);// ADMIN
        return ResponseEntity.ok(profileService.getById(id));
    }


    @GetMapping("/pagination")
    public ResponseEntity<PageImpl<ProfileDTO>> pagination(
            @RequestParam(value = "page", defaultValue = "1") int page,
            @RequestParam(value = "size", defaultValue = "10") int size,@RequestHeader("Authorization")String token) {
        checkRole(token);
        return ResponseEntity.ok(profileService.pagenation(PageUtil.page(page), size));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Boolean> delete(@PathVariable("id") Integer id,@RequestHeader("Authorization")String token) {
        checkRole(token);
        return ResponseEntity.ok(profileService.delete(id));
    }


//    // Buni to'liq keyinroq qilamiz. Attach mavzusida
//    @PutMapping("/photo")
//    public ResponseEntity<Boolean> update(@RequestHeader("ProfileId") Integer currentProfileId,
//                                          @Valid @RequestBody ProfileUpdatePhotoDTO dto) {
//        return ResponseEntity.ok(profileService.updatePhoto(currentProfileId, dto));
//    }

    @PostMapping("/filter") // ADMIN
    public ResponseEntity<Page<ProfileDTO>> filter(@RequestBody ProfileFilterDTO filter,
                                                   @RequestParam(value = "page", defaultValue = "1") int page,
                                                   @RequestParam(value = "size", defaultValue = "10") int size,
                                                   @RequestHeader("Authorization")String token) {
        checkRole(token);
        return ResponseEntity.ok(profileService.filter(filter, page - 1, size));
    }

    private void checkRole(String token){
        JwtDTO jwtUtil=JwtUtil.decode(token);
        if (!jwtUtil.getRoles().contains(ProfileRoleEnum.ROLE_ADMIN)){
            throw new AppAccesDeniedExseption("you do not have permission");
        }
    }




}
