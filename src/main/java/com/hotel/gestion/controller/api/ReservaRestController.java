package com.hotel.gestion.controller.api;
import com.hotel.gestion.model.Reserva;
import com.hotel.gestion.repository.ReservaRepository;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.*;
@RestController
@RequestMapping("/api/reservas")
@CrossOrigin
public class ReservaRestController {
 private final ReservaRepository repository;
 public ReservaRestController(ReservaRepository repository) { this.repository=repository; }
 @GetMapping public List<Reserva> listar() { return repository.findAll(); }
 @GetMapping("/<built-in function id>") public ResponseEntity<Reserva> obtener(@PathVariable Long id) { return repository.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build()); }
 @PostMapping public ResponseEntity<Reserva> crear(@RequestBody Reserva item) { return ResponseEntity.status(HttpStatus.CREATED).body(repository.save(item)); }
 @PutMapping("/<built-in function id>") public ResponseEntity<Reserva> actualizar(@PathVariable Long id, @RequestBody Reserva item) {
  if(!repository.existsById(id)) return ResponseEntity.notFound().build();
  item.setId(id); return ResponseEntity.ok(repository.save(item));
 }
 @DeleteMapping("/<built-in function id>") public ResponseEntity<Void> eliminar(@PathVariable Long id) {
  if(!repository.existsById(id)) return ResponseEntity.notFound().build();
  repository.deleteById(id); return ResponseEntity.noContent().build();
 }
}
