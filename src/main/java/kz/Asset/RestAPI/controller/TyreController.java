package kz.Asset.RestAPI.controller;

import kz.Asset.RestAPI.dto.AddTyreDto;
import kz.Asset.RestAPI.dto.GetTyreDto;
import kz.Asset.RestAPI.dto.UpdateTyreDto;
import kz.Asset.RestAPI.entity.Tyre;
import kz.Asset.RestAPI.service.TyreService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping(value = "/tyre")
public class TyreController {
    private final TyreService tyreService;
    @GetMapping("/getAll")
    public ResponseEntity<List<GetTyreDto>> getAll(){
        return ResponseEntity.status(HttpStatus.OK).body(tyreService.getAllTyres());
    }
    @GetMapping("/getTyre/{id}")
    public ResponseEntity<GetTyreDto> getTyre(@PathVariable Long id){
        return ResponseEntity.status(HttpStatus.OK).body(tyreService.getTyre(id));
    }
    @PostMapping("/add")
    public ResponseEntity<AddTyreDto> addTyre(@RequestBody AddTyreDto addTyreDto){
        return ResponseEntity.ok(tyreService.addTyre(addTyreDto));
    }
    @DeleteMapping("/delete")
    public ResponseEntity<Void> deleteTyre(@RequestParam(name = "id") Long id){
        tyreService.deleteTyre(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).body(null);
    }
    @PutMapping("/update")
    public ResponseEntity<UpdateTyreDto> updateTyre(@RequestParam(name = "id") Long id,
                                                    @RequestBody UpdateTyreDto updateTyreDto){
        return ResponseEntity.ok(tyreService.updateTyre(id,updateTyreDto));
    }
}
