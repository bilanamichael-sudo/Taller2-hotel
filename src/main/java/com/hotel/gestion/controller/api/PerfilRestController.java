package com.hotel.gestion.controller.api;
import com.hotel.gestion.model.Perfil;
import com.hotel.gestion.repository.PerfilRepository;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.*;
@RestController
@RequestMapping("/api/perfiles")
@CrossOrigin
public class PerfilRestController {
 private final PerfilRepository repository;
 public PerfilRestController(PerfilRepository repository) { this.repository=repository; }
 @GetMapping public List<Perfil> listar() { return repository.findAll(); }
 @GetMapping("/<built-in function id>") public ResponseEntity<Perfil> obtener(@PathVariable Long id) { return repository.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build()); }
 @PostMapping public ResponseEntity<Perfil> crear(@RequestBody Perfil item) { return ResponseEntity.status(HttpStatus.CREATED).body(repository.save(item)); }
 @PutMapping("/<built-in function id>") public ResponseEntity<Perfil> actualizar(@PathVariable Long id, @RequestBody Perfil item) {
  if(!repository.existsById(id)) return ResponseEntity.notFound().build();
  item.setId(id); return ResponseEntity.ok(repository.save(item));
 }
 @DeleteMapping("/<built-in function id>") public ResponseEntity<Void> eliminar(@PathVariable Long id) {
  if(!repository.existsById(id)) return ResponseEntity.notFound().build();
  repository.deleteById(id); return ResponseEntity.noContent().build();
 }
}
