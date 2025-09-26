package run;

import dao.VisitDao;
import models.Visita;
import util.Conexion;
import java.sql.Connection;

public class Main {
    public static void main(String[] args) {

        Visita visita = new Visita("Diego Mora", "12345",
                "diego@mora.com", "JADG", "Consulta");

        VisitDao dao = new VisitDao();

        dao.agregar(visita);
    }
}
