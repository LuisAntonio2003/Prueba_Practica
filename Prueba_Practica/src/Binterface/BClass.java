/*
    5.-	Se tienen las clases BInterfaceyBClass:
packagemx.misInterfaces;
publicinterfaceBInterface {
	publicCollectiongetNombres();
	publicCollectiongetCalificaciones(String nombre);
}
-------------------------------------------------------------------
packagemx.misClases;
publicclassBClassimplementsBInterface {

	publicCollectiongetNombres(){
		System.out.println(“### BClass.getNombres ###”);
		Map nombres = new HashMap();
		Return nombres;
	}
	publicCollectiongetCalificaciones(String nombre){
		System.out.println(“### BClass.getCalificaciones ###”);
		Map calificaciones = new HashMap();
		Return calificaciones;
	}
	publicCollectiongetPromedio(String nombre){
		System.out.println(“### BClass.getPromedio ###”);
		Map promedio = new HashMap();
		return promedio;
	}
}
a.-	¿Se tiene o no algún error en la definición de las clases anteriores? SI HAY UN ERROR AL DEFINIR LA CLASE BClass y este se encuentra en las sentencias Return en
    GetNombres() y GetCalificaciones()
b.-	Justifique la respuesta de la pregunta anterior.
c.-	¿Qué se necesitaría hacer para que no hubiese errores? (Contestar en caso de que la respuesta haya sido afirmativa) Para que el programa pueda compilar exitosamente
    se debe corregir Return a return en los métodos mencionados.

 */

package Binterface;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

public class BClass implements BInterface{

    // metodo para obtener los nombres
    @Override
    public Collection getNombres() {
        System.out.println("### BClass.getNombres ###");
        Map nombres = new HashMap();
        return nombres.values();
    }

    // obtiene las calificaciones
    @Override
    public Collection getCalificaciones(String nombre) {
        System.out.println("### BClass.getCalificaciones ###");
        Map calificaciones = new HashMap();
        return calificaciones.values();
    }

    // obtiene el promedio
    public Collection getPromedio(String nombre) {
        System.out.println("### BClass.getPromedio ###");
        Map promedio = new HashMap();
        return promedio.values();
    }
}
