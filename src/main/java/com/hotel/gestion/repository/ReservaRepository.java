package com.hotel.gestion.repository;
import com.hotel.gestion.model.Reserva;
import org.springframework.data.jpa.repository.JpaRepository;
public interface ReservaRepository extends JpaRepository<Reserva, Long> {}
