package com.hotel.gestion.model;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.*;
import com.fasterxml.jackson.annotation.JsonIgnore;
@Entity @Table(name="servicios")
public class Servicio {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false) private String nombre;
 @Column(length=500) private String descripcion;
 @Column(nullable=false) private BigDecimal precio;
 @ManyToMany(mappedBy="servicios") @JsonIgnore private Set<Reserva> reservas=new HashSet<>();
 public Servicio() {}
 public Long getId(){return id;} public void setId(Long v){id=v;}
 public String getNombre(){return nombre;} public void setNombre(String v){nombre=v;}
 public String getDescripcion(){return descripcion;} public void setDescripcion(String v){descripcion=v;}
 public BigDecimal getPrecio(){return precio;} public void setPrecio(BigDecimal v){precio=v;}
 public Set<Reserva> getReservas(){return reservas;} public void setReservas(Set<Reserva> v){reservas=v;}
}
