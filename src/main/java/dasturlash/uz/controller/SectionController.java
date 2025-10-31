package dasturlash.uz.controller;


import dasturlash.uz.dto.SectionDTO;
import dasturlash.uz.enums.AppLanguageEnum;
import dasturlash.uz.service.SectionService;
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
    public ResponseEntity<SectionDTO> create(@Valid @RequestBody SectionDTO dto){
        return ResponseEntity.ok(sectionService.create(dto));
    }


    @PutMapping("{id}")
    public ResponseEntity<Boolean> update(@RequestBody SectionDTO dto, @PathVariable("id") Integer id){
        return ResponseEntity.ok(sectionService.update(dto,id));
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Boolean> delete(@PathVariable("id")Integer id){
        return ResponseEntity.ok(sectionService.delete(id));
    }

    @GetMapping("")
    public ResponseEntity<List<SectionDTO>> getAll(){
        return ResponseEntity.ok(sectionService.getAll());
    }

    @GetMapping("/lang")
    public ResponseEntity<List<SectionDTO>> getByLang(@RequestHeader(value = "Accept-Language",defaultValue = "UZ")AppLanguageEnum language){
        return ResponseEntity.ok(sectionService.getByLang(language));
    }
}
