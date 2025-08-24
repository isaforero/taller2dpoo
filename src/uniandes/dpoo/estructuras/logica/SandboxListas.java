package uniandes.dpoo.estructuras.logica;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/**
 * Esta clase tiene un conjunto de métodos para practicar operaciones sobre listas de enteros y de cadenas.
 *
 * Todos los métodos deben operar sobre los atributos listaEnteros y listaCadenas.
 * No pueden agregarse nuevos atributos.
 * Implemente los métodos usando operaciones sobre listas (no use arreglos salvo donde se pida).
 * Intente usar varias formas de recorrer las listas (while, for, for each, iteradores ... )
 */
public class SandboxListas
{
    /**
     * Una lista de enteros para realizar varias de las siguientes operaciones.
     */
    private List<Integer> listaEnteros;

    /**
     * Una lista de cadenas para realizar varias de las siguientes operaciones
     */
    private List<String> listaCadenas;

    /**
     * Crea una nueva instancia de la clase con las dos listas inicializadas pero vacías
     */
    public SandboxListas( )
    {
        listaEnteros = new ArrayList<Integer>( );
        listaCadenas = new LinkedList<String>( );
    }

    // ---------------- Copias ----------------

    public List<Integer> getCopiaEnteros( )
    {
        return new ArrayList<Integer>(listaEnteros);
    }

    public List<String> getCopiaCadenas( )
    {
        return new ArrayList<String>(listaCadenas);
    }

    public int[] getEnterosComoArreglo( )
    {
        int[] copia = new int[listaEnteros.size()];
        for (int i = 0; i < listaEnteros.size(); i++)
        {
            copia[i] = listaEnteros.get(i);
        }
        return copia;
    }

    // ---------------- Cantidades ----------------

    public int getCantidadEnteros( )
    {
        return listaEnteros.size();
    }

    public int getCantidadCadenas( )
    {
        return listaCadenas.size();
    }

    // ---------------- Agregar ----------------

    public void agregarEntero( int entero )
    {
        listaEnteros.add(entero);
    }

    public void agregarCadena( String cadena )
    {
        listaCadenas.add(cadena);
    }

    // ---------------- Eliminar por valor ----------------

    public void eliminarEntero( int valor )
    {
        // sin removeIf (Java 7): usar iterador
        Iterator<Integer> it = listaEnteros.iterator();
        while (it.hasNext())
        {
            if (it.next() == valor)
            {
                it.remove();
            }
        }
    }

    public void eliminarCadena( String cadena )
    {
        Iterator<String> it = listaCadenas.iterator();
        while (it.hasNext())
        {
            String s = it.next();
            if (cadena == null ? s == null : cadena.equals(s))
            {
                it.remove();
            }
        }
    }

    // ---------------- Insertar / eliminar por posición ----------------

    public void insertarEntero( int entero, int posicion )
    {
        if (posicion <= 0)
        {
            listaEnteros.add(0, entero);
        }
        else if (posicion >= listaEnteros.size())
        {
            listaEnteros.add(entero); // al final
        }
        else
        {
            listaEnteros.add(posicion, entero);
        }
    }

    public void eliminarEnteroPorPosicion( int posicion )
    {
        if (posicion >= 0 && posicion < listaEnteros.size())
        {
            listaEnteros.remove(posicion);
        }
    }

    // ---------------- Reiniciar listas ----------------

    public void reiniciarArregloEnteros( double[] valores )
    {
        listaEnteros.clear();
        if (valores != null)
        {
            for (int i = 0; i < valores.length; i++)
            {
                // truncamiento hacia 0
                listaEnteros.add((int) valores[i]);
            }
        }
    }

    public void reiniciarArregloCadenas( List<Object> objetos )
    {
        listaCadenas.clear();
        if (objetos != null)
        {
            for (Object o : objetos)
            {
                listaCadenas.add(String.valueOf(o));
            }
        }
    }

    // ---------------- Transformaciones ----------------

    public void volverPositivos( )
    {
        for (int i = 0; i < listaEnteros.size(); i++)
        {
            int v = listaEnteros.get(i);
            if (v < 0) v = -v;
            listaEnteros.set(i, v);
        }
    }

    public void organizarEnteros( )
    {
        // Descendente (prev >= curr en los tests)
        Collections.sort(listaEnteros, Comparator.reverseOrder());
    }

    public void organizarCadenas( )
    {
        // Descendente lexicográfico (prev.compareTo(curr) >= 0)
        Collections.sort(listaCadenas, Comparator.reverseOrder());
    }

    // ---------------- Contadores ----------------

    public int contarApariciones( int valor )
    {
        int count = 0;
        for (int v : listaEnteros)
        {
            if (v == valor) count++;
        }
        return count;
    }

    public int contarApariciones( String cadena )
    {
        // Los enunciados del taller suelen pedir ignorar mayúsculas/minúsculas:
        // implementamos búsqueda case-insensitive.
        int count = 0;
        if (cadena == null)
        {
            for (String s : listaCadenas)
            {
                if (s == null) count++;
            }
        }
        else
        {
            String needle = cadena.toLowerCase();
            for (String s : listaCadenas)
            {
                if (s != null && s.toLowerCase().equals(needle))
                {
                    count++;
                }
            }
        }
        return count;
    }

    public int contarEnterosRepetidos( )
    {
        // Cantidad de VALORES DISTINTOS que aparecen más de una vez
        int repetidos = 0;
        List<Integer> vistos = new ArrayList<Integer>();

        for (int i = 0; i < listaEnteros.size(); i++)
        {
            int valor = listaEnteros.get(i);
            if (!vistos.contains(valor))
            {
                vistos.add(valor);
                int apariciones = 1;
                for (int j = i + 1; j < listaEnteros.size(); j++)
                {
                    if (listaEnteros.get(j) == valor) apariciones++;
                }
                if (apariciones > 1) repetidos++;
            }
        }
        return repetidos;
    }

    // ---------------- Comparación con arreglo ----------------

    public boolean compararArregloEnteros( int[] otroArreglo )
    {
        if (otroArreglo == null || otroArreglo.length != listaEnteros.size())
            return false;

        for (int i = 0; i < otroArreglo.length; i++)
        {
            if (listaEnteros.get(i) != otroArreglo[i]) return false;
        }
        return true;
    }

    // ---------------- Generación aleatoria ----------------

    public void generarEnteros( int cantidad, int minimo, int maximo )
    {
        listaEnteros.clear();
        if (cantidad <= 0 || minimo > maximo)
        {
            return;
        }

        int rango = (maximo - minimo + 1); // inclusivo
        for (int i = 0; i < cantidad; i++)
        {
            // Math.random() en [0,1) -> [0,rango) -> entero en [minimo, maximo]
            int v = minimo + (int) Math.floor(Math.random() * rango);
            listaEnteros.add(v);
        }
    }
}
