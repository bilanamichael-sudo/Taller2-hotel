package com.hotel.gestion.controller.api;
import com.hotel.gestion.model.Servicio;
import com.hotel.gestion.repository.ServicioRepository;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.*;
@RestController
@RequestMapping("/api/servicios")
@CrossOrigin
public class ServicioRestController {
 private final ServicioRepository repository;
 public ServicioRestController(ServicioRepository repository) { this.repository=repository; }
 @GetMapping public List<Servicio> listar() { return repository.findAll(); }
 @GetMapping("/<built-in function id>") public ResponseEntity<Servicio> obtener(@PathVariable Long id) { return repository.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build()); }
 @PostMapping public ResponseEntity<Servicio> crear(@RequestBody Servicio item) { return ResponseEntity.status(HttpStatus.CREATED).body(repository.save(item)); }
 @PutMapping("/<built-in function id>") public ResponseEntity<Servicio> actualizar(@PathVariable Long id, @RequestBody Servicio item) {
  if(!repository.existsById(id)) return ResponseEntity.notFound().build();
  item.setId(id); return ResponseEntity.ok(repository.save(item));
 }
 @DeleteMapping("/<built-in function id>") public ResponseEntity<Void> eliminar(@PathVariable Long id) {
  if(!repository.existsById(id)) return ResponseEntity.notFound().build();
  repository.deleteById(id); return ResponseEntity.noContent().build();
 }
}
