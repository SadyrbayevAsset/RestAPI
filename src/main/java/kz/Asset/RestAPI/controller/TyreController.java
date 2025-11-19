package kz.Asset.RestAPI.controller;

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
    public ResponseEntity<List<Tyre>> getAll(){
        return ResponseEntity.status(HttpStatus.OK).body(tyreService.getAllTyres());
    }
    @GetMapping("/getTyre/{id}")
    public ResponseEntity<Tyre> getTyre(@PathVariable Long id){
        return ResponseEntity.status(HttpStatus.OK).body(tyreService.getTyre(id));
    }
    @PostMapping("/add")
    public ResponseEntity<Tyre> addTyre(@RequestBody Tyre tyre){
        return ResponseEntity.ok(tyreService.addTyre(tyre));
    }
    @DeleteMapping("/delete")
    public ResponseEntity<Void> deleteTyre(@RequestParam(name = "id") Long id){
        tyreService.deleteTyre(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).body(null);
    }
    @PutMapping("/update")
    public ResponseEntity<Tyre> updateTyre(@RequestParam(name = "id") Long id,
                                           @RequestBody Tyre tyre){
        return ResponseEntity.ok(tyreService.updateTyre(id,tyre));
    }
}
