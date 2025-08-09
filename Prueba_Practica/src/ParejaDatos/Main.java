package ParejaDatos;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // lista encargada de almacenar la pareja de datos
        List<ParejaDatos> listaCampos = new ArrayList<>();

        listaCampos.add(new ParejaDatos(1, "Uno"));
        listaCampos.add(new ParejaDatos(2, "Dos"));
        listaCampos.add(new ParejaDatos(1, "Uno"));
        listaCampos.add(new ParejaDatos(3, "Tres"));
        listaCampos.add(new ParejaDatos(4, "Cuatro"));
        listaCampos.add(new ParejaDatos(5, "Cinco"));

        // Bucle para el recorrido del arryList
        for (ParejaDatos campo : listaCampos) {
            System.out.println("idCampo -> " + campo.getIdCampo() + "; valorCampo -> " + campo.getValorCampo());
        }
    }
}
