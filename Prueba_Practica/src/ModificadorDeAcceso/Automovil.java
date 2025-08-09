package ModificadorDeAcceso;

/*
    3.-	Se necesita que color se pueda acceder solamente para vehículo.Dado el siguiente ejemplo, ¿Qué tipo de modificador de acceso seria el adecuado y por qué?
 */
public class Automovil {
    private String color;

    // GETTERS AND SETTER PARA ACCEDER AL COLOR DEL VEHICULO
    public String getColor() {
        return color;
    }
    public void setColor(String color) {
        this.color = color;
    }
}
