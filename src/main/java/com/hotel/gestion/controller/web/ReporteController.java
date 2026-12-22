package com.hotel.gestion.controller.web;
import com.hotel.gestion.service.ReportePdfService;
import org.springframework.http.*;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import java.io.IOException;
@Controller
public class ReporteController {
 private final ReportePdfService service;
 public ReporteController(ReportePdfService service){this.service=service;}
 @GetMapping("/reportes/reservas.pdf") @ResponseBody
 public ResponseEntity<byte[]> reporte() throws IOException {
  byte[] pdf=service.generarReporteReservas();
  return ResponseEntity.ok().contentType(MediaType.APPLICATION_PDF)
   .header(HttpHeaders.CONTENT_DISPOSITION,"attachment; filename=reporte-reservas.pdf").body(pdf);
 }
}
