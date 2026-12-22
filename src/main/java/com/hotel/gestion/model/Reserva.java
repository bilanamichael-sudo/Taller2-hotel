package com.hotel.gestion.model;
import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.*;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
@Entity @Table(name="reservas")
public class Reserva {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false) private LocalDate fechaEntrada;
 @Column(nullable=false) private LocalDate fechaSalida;
 @Column(nullable=false) private String estado="PENDIENTE";
 @ManyToOne(optional=false) @JoinColumn(name="huesped_id") @JsonIgnoreProperties({"reservas","perfil"}) private Huesped huesped;
 @ManyToOne(optional=false) @JoinColumn(name="habitacion_id") @JsonIgnoreProperties({"reservas"}) private Habitacion habitacion;
 @ManyToMany @JoinTable(name="reservas_servicios", joinColumns=@JoinColumn(name="reserva_id"), inverseJoinColumns=@JoinColumn(name="servicio_id"))
 @JsonIgnoreProperties({"reservas"}) private Set<Servicio> servicios=new HashSet<>();
 public Reserva() {}
 public Long getId(){return id;} public void setId(Long v){id=v;}
 public LocalDate getFechaEntrada(){return fechaEntrada;} public void setFechaEntrada(LocalDate v){fechaEntrada=v;}
 public LocalDate getFechaSalida(){return fechaSalida;} public void setFechaSalida(LocalDate v){fechaSalida=v;}
 public String getEstado(){return estado;} public void setEstado(String v){estado=v;}
 public Huesped getHuesped(){return huesped;} public void setHuesped(Huesped v){huesped=v;}
 public Habitacion getHabitacion(){return habitacion;} public void setHabitacion(Habitacion v){habitacion=v;}
 public Set<Servicio> getServicios(){return servicios;} public void setServicios(Set<Servicio> v){servicios=v;}
}
