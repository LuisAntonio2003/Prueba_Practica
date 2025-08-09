
/*
    4.-	Se tienen las clases  AInterface y AClass:
packagemx.miInterface;
public interface AInterface {
	publicCollectiongetEstados();
	publicCollectiongetMunicipios(intidEdo);
	}
-------------------------------------------------------
packagemx.misClases;
publicclassAClassimplementsAInerface {
	publicCollectiongetEstados(){
		System.out.println(“### AClass.getEstados ###”);

		Map estados = new HashMap();
		return estados;
	}
}
a.-	¿Se tiene o no algún error en la definición de las clases anteriores? El error se presensta en: AClass ya que no implementa todos los módulos de AInterface
b.-	Justifique la respuesta de la pregunta anterior.

c.-	¿Qué se necesitaría hacer para que no hubiese errores? (Contestar en caso de que la respuesta haya sido afirmativa) Se tendría que implementar el método getMunicipios
    que se encuentra definido en AInterface.

* */

package Clases;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;


public class AClass implements  AInterface{
    @Override
    public Collection getEstados() {
        System.out.println("### AClass.getEstados ###");
        Map estados = new HashMap();
        // Lógica para obtener estados
        return estados.values();
    }

    @Override
    public Collection getMunicipios(int idEdo) {
        System.out.println("### AClass.getMunicipios ###");
        Map municipios = new HashMap();
        // Lógica para obtener municipios según el idEstado
        return municipios.values();
    }
}
