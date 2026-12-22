package com.hotel.gestion.model;
import jakarta.persistence.*;
import java.util.*;
import com.fasterxml.jackson.annotation.JsonIgnore;
@Entity @Table(name="huespedes")
public class Huesped {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false) private String nombres;
 @Column(nullable=false) private String apellidos;
 @Column(nullable=false, unique=true) private String correo;
 @OneToOne(cascade=CascadeType.ALL) @JoinColumn(name="perfil_id", unique=true) private Perfil perfil;
 @OneToMany(mappedBy="huesped") @JsonIgnore private List<Reserva> reservas=new ArrayList<>();
 public Huesped() {}
 public Long getId(){return id;} public void setId(Long v){id=v;}
 public String getNombres(){return nombres;} public void setNombres(String v){nombres=v;}
 public String getApellidos(){return apellidos;} public void setApellidos(String v){apellidos=v;}
 public String getCorreo(){return correo;} public void setCorreo(String v){correo=v;}
 public Perfil getPerfil(){return perfil;} public void setPerfil(Perfil v){perfil=v;}
 public List<Reserva> getReservas(){return reservas;} public void setReservas(List<Reserva> v){reservas=v;}
}
