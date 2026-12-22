package com.hotel.gestion.model;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.*;
import com.fasterxml.jackson.annotation.JsonIgnore;
@Entity @Table(name="habitaciones")
public class Habitacion {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false, unique=true) private String numero;
 @Column(nullable=false) private String tipo;
 @Column(nullable=false) private BigDecimal precioNoche;
 @Column(nullable=false) private boolean disponible=true;
 @OneToMany(mappedBy="habitacion") @JsonIgnore private List<Reserva> reservas=new ArrayList<>();
 public Habitacion() {}
 public Long getId(){return id;} public void setId(Long v){id=v;}
 public String getNumero(){return numero;} public void setNumero(String v){numero=v;}
 public String getTipo(){return tipo;} public void setTipo(String v){tipo=v;}
 public BigDecimal getPrecioNoche(){return precioNoche;} public void setPrecioNoche(BigDecimal v){precioNoche=v;}
 public boolean isDisponible(){return disponible;} public void setDisponible(boolean v){disponible=v;}
 public List<Reserva> getReservas(){return reservas;} public void setReservas(List<Reserva> v){reservas=v;}
}
