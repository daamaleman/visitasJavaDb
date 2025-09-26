package interfaces;

import models.Visita;

import java.util.ArrayList;

public interface IVisit {

    void agregar(Visita visita);

    ArrayList<Visita> listaVisitas();
}
