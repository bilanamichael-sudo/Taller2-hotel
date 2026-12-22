package com.hotel.gestion.controller.web;
import com.hotel.gestion.repository.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
@Controller
public class HomeController {
 private final HuespedRepository huespedes; private final HabitacionRepository habitaciones;
 private final ReservaRepository reservas; private final ServicioRepository servicios;
 public HomeController(HuespedRepository h,HabitacionRepository ha,ReservaRepository r,ServicioRepository s){huespedes=h;habitaciones=ha;reservas=r;servicios=s;}
 @GetMapping("/") public String inicio(Model model){
  model.addAttribute("totalHuespedes",huespedes.count()); model.addAttribute("totalHabitaciones",habitaciones.count());
  model.addAttribute("totalReservas",reservas.count()); model.addAttribute("totalServicios",servicios.count());
  return "index";
 }
}
