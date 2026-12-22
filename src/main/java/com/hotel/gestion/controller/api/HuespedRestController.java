package com.hotel.gestion.controller.api;
import com.hotel.gestion.model.Huesped;
import com.hotel.gestion.repository.HuespedRepository;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.*;
@RestController
@RequestMapping("/api/huespedes")
@CrossOrigin
public class HuespedRestController {
 private final HuespedRepository repository;
 public HuespedRestController(HuespedRepository repository) { this.repository=repository; }
 @GetMapping public List<Huesped> listar() { return repository.findAll(); }
 @GetMapping("/<built-in function id>") public ResponseEntity<Huesped> obtener(@PathVariable Long id) { return repository.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build()); }
 @PostMapping public ResponseEntity<Huesped> crear(@RequestBody Huesped item) { return ResponseEntity.status(HttpStatus.CREATED).body(repository.save(item)); }
 @PutMapping("/<built-in function id>") public ResponseEntity<Huesped> actualizar(@PathVariable Long id, @RequestBody Huesped item) {
  if(!repository.existsById(id)) return ResponseEntity.notFound().build();
  item.setId(id); return ResponseEntity.ok(repository.save(item));
 }
 @DeleteMapping("/<built-in function id>") public ResponseEntity<Void> eliminar(@PathVariable Long id) {
  if(!repository.existsById(id)) return ResponseEntity.notFound().build();
  repository.deleteById(id); return ResponseEntity.noContent().build();
 }
}
