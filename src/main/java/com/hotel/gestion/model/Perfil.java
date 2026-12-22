package com.hotel.gestion.model;
import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnore;
@Entity @Table(name="perfiles")
public class Perfil {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 private String telefono;
 private String direccion;
 @Column(length=500) private String observaciones;
 @OneToOne(mappedBy="perfil") @JsonIgnore private Huesped huesped;
 public Perfil() {}
 public Long getId(){return id;} public void setId(Long id){this.id=id;}
 public String getTelefono(){return telefono;} public void setTelefono(String v){telefono=v;}
 public String getDireccion(){return direccion;} public void setDireccion(String v){direccion=v;}
 public String getObservaciones(){return observaciones;} public void setObservaciones(String v){observaciones=v;}
 public Huesped getHuesped(){return huesped;} public void setHuesped(Huesped v){huesped=v;}
}
