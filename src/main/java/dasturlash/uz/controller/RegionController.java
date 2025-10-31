package dasturlash.uz.controller;

import dasturlash.uz.dto.RegionDTO;
import dasturlash.uz.enums.AppLanguageEnum;
import dasturlash.uz.service.RegionService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/region")
    public class RegionController {

        @Autowired
        private RegionService regionService;

        @PostMapping({"", "/"}) //   localhost:8080/api/v1/region
        public ResponseEntity<RegionDTO> create(@Valid @RequestBody RegionDTO dto) {
            return ResponseEntity.ok(regionService.create(dto));
        }

        @PutMapping("/{id}")
        public ResponseEntity<Boolean> update(@RequestBody RegionDTO dto, @PathVariable("id") Integer id){
            return ResponseEntity.ok(regionService.update(dto,id));
        }
        @DeleteMapping("/{id}")
        public ResponseEntity<Boolean> getById(@PathVariable("id") Integer id){
            return ResponseEntity.ok(regionService.delete(id));

        }

        @GetMapping("")
        public ResponseEntity<List<RegionDTO>> getList(){
            return ResponseEntity.ok(regionService.getRegionList());
        }


        @GetMapping("/lang")
        public ResponseEntity<List<RegionDTO>> getByLang(@RequestHeader(name = "Accept-Language",defaultValue = "UZ")AppLanguageEnum language){
            return ResponseEntity.ok(regionService.getByLang(language));
        }
    }


