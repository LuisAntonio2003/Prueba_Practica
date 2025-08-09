package ParejaDatos;/*
* SE TIENE LA SIGUIENTE LISTA CON LOS SIGUIENTES DATOS:
*
    idCampo ->1;  	valorCampo -> Uno
    idCampo ->2;  	valorCampo -> Dos
    idCampo ->1;	valorCampo -> Uno
    idCampo ->3;	valorCampo -> Tres
    idCampo ->4;	valorCampo -> Cuatro
    idCampo ->5;	valorCampo -> Cinco

    a.-	Se necesita que estas parejas de datos se guarden en un objeto (definido por usted) y que a su vez este objeto se inserte en un tipo de dato “List”.

    b.-	Una vez que ha creado el objeto de tipo “List” del punto anterior, ¿cuál sería el código para iterar dicha lista e imprimir los valores de los campos “idCampo” y “valorCampo”?

* */

public class ParejaDatos {
    private int idCampo;
    private String valorCampo;

    // CONSTRUCTOR
    public ParejaDatos(int idCampo, String valorCampo) {
        this.idCampo = idCampo;
        this.valorCampo = valorCampo;
    }

    // GETTERS AND SETTERS
    public int getIdCampo() {
        return idCampo;
    }

    public void setIdCampo(int idCampo) {
        this.idCampo = idCampo;
    }

    public String getValorCampo() {
        return valorCampo;
    }

    public void setValorCampo(String valorCampo) {
        this.valorCampo = valorCampo;
    }
}
