package com.hotel.gestion.controller.api;
import com.hotel.gestion.model.Habitacion;
import com.hotel.gestion.repository.HabitacionRepository;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.*;
@RestController
@RequestMapping("/api/habitaciones")
@CrossOrigin
public class HabitacionRestController {
 private final HabitacionRepository repository;
 public HabitacionRestController(HabitacionRepository repository) { this.repository=repository; }
 @GetMapping public List<Habitacion> listar() { return repository.findAll(); }
 @GetMapping("/<built-in function id>") public ResponseEntity<Habitacion> obtener(@PathVariable Long id) { return repository.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build()); }
 @PostMapping public ResponseEntity<Habitacion> crear(@RequestBody Habitacion item) { return ResponseEntity.status(HttpStatus.CREATED).body(repository.save(item)); }
 @PutMapping("/<built-in function id>") public ResponseEntity<Habitacion> actualizar(@PathVariable Long id, @RequestBody Habitacion item) {
  if(!repository.existsById(id)) return ResponseEntity.notFound().build();
  item.setId(id); return ResponseEntity.ok(repository.save(item));
 }
 @DeleteMapping("/<built-in function id>") public ResponseEntity<Void> eliminar(@PathVariable Long id) {
  if(!repository.existsById(id)) return ResponseEntity.notFound().build();
  repository.deleteById(id); return ResponseEntity.noContent().build();
 }
}
