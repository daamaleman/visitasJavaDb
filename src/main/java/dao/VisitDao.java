package dao;

import interfaces.IVisit;
import models.Visita;
import org.postgresql.core.ConnectionFactory;
import util.Conexion;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.ArrayList;

public class VisitDao implements IVisit {

    @Override
    public void agregar(Visita visita) {
        String sql = "INSERT INTO visit (visitor_name, visitor_document, visitor_email, host_name, reason) VALUES (?,?,?,?,?)";
        try (Connection conn = Conexion.get(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, visita.getVisitorName());
            ps.setString(2, visita.getVisitorDocument());
            ps.setString(3, visita.getVisitorEmail());
            ps.setString(4, visita.getHostName());
            ps.setString(5, visita.getReason());
            ps.executeUpdate();
            ps.close();
            System.out.println("Registro Agregado");
        }catch(Exception e){
            System.out.println("Error al Agregar");
        }
    }

    @Override
    public ArrayList<Visita> listaVisitas() {
        return null;
    }
}
