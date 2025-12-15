/*
 * @author Torres Cruz Kevin Alan
 */

import interfaces.ArreglosInterface;
import modulos.*;

public class ManejadorLista implements ArreglosInterface 
{

    @Override
    public Empleado[] regresarReversa(Empleado[] arreglo) throws IllegalArgumentException, IllegalStateException 
    {
        if (arreglo == null)
            throw new IllegalArgumentException("El arreglo no puede ser null");
        
        if (arreglo.length == 0)
            throw new IllegalStateException("El arreglo está vacío");
        

        Empleado[] reverso = new Empleado[arreglo.length];
        for (int i = 0; i < arreglo.length; i++)
            reverso[i] = arreglo[arreglo.length - 1 - i];
        
        return reverso;
    }

    @Override
    public Empleado[] agregarElemento(Empleado[] arreglo, Empleado empleado) throws IllegalArgumentException 
    {
        if (arreglo == null || empleado == null)
            throw new IllegalArgumentException("El arreglo y el empleado no pueden ser null");
        

        Empleado[] nuevo = new Empleado[arreglo.length + 1];
        for (int i = 0; i < arreglo.length; i++)
            nuevo[i] = arreglo[i];
        
        nuevo[arreglo.length] = empleado;
        return nuevo;
    }

    @Override
    public Empleado buscarElemento(Empleado[] arreglo, int posicion) throws IllegalArgumentException, IndexOutOfBoundsException 
    {
        if (arreglo == null)
            throw new IllegalArgumentException("El arreglo no puede ser null");
        
        if (posicion < 0 || posicion >= arreglo.length)
            throw new IndexOutOfBoundsException("Posición inválida: " + posicion);
        
        return arreglo[posicion];
    }

    @Override
    public Empleado[] eliminarElemento(Empleado[] arreglo, int posicion) throws IllegalArgumentException, IndexOutOfBoundsException 
    {
        if (arreglo == null) 
            throw new IllegalArgumentException("El arreglo no puede ser null");
        
        if (posicion < 0 || posicion >= arreglo.length)
            throw new IndexOutOfBoundsException("Posición inválida: " + posicion);
        

        Empleado[] nuevo = new Empleado[arreglo.length - 1];
        int j = 0;
        for (int i = 0; i < arreglo.length; i++) 
        {
            if (i != posicion)
                nuevo[j++] = arreglo[i];
        }
        return nuevo;
    }
}
