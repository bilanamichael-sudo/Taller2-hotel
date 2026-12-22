package com.hotel.gestion.service;
import com.hotel.gestion.repository.ReservaRepository;
import com.hotel.gestion.model.Reserva;
import org.apache.pdfbox.pdmodel.*;
import org.apache.pdfbox.pdmodel.font.*;
import org.springframework.stereotype.Service;
import java.io.*;
import java.util.List;
@Service
public class ReportePdfService {
 private final ReservaRepository reservas;
 public ReportePdfService(ReservaRepository reservas){this.reservas=reservas;}
 public byte[] generarReporteReservas() throws IOException {
  try(PDDocument doc=new PDDocument(); ByteArrayOutputStream out=new ByteArrayOutputStream()){
   PDPage page=new PDPage(); doc.addPage(page);
   try(PDPageContentStream cs=new PDPageContentStream(doc,page)){
    float y=750;
    cs.beginText(); cs.setFont(new PDType1Font(Standard14Fonts.FontName.HELVETICA_BOLD),16); cs.newLineAtOffset(50,y); cs.showText("REPORTE DE RESERVAS - HOTEL"); cs.endText();
    y-=35;
    List<Reserva> lista=reservas.findAll();
    for(Reserva r:lista){
     String huesped=r.getHuesped()!=null?r.getHuesped().getNombres()+" "+r.getHuesped().getApellidos():"Sin huesped";
     String habitacion=r.getHabitacion()!=null?r.getHabitacion().getNumero():"Sin habitacion";
     String linea="Reserva #"+r.getId()+" | Huesped: "+huesped+" | Habitacion: "+habitacion+" | Entrada: "+r.getFechaEntrada()+" | Salida: "+r.getFechaSalida();
     if(y<60){cs.close(); page=new PDPage(); doc.addPage(page); y=750;}
     cs.beginText(); cs.setFont(new PDType1Font(Standard14Fonts.FontName.HELVETICA),9); cs.newLineAtOffset(40,y); cs.showText(linea.replaceAll("[^\\x20-\\x7E]","?")); cs.endText(); y-=18;
    }
   }
   doc.save(out); return out.toByteArray();
  }
 }
}
