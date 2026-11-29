/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pila;

/**
 *
 * @author gerardo cruz hernández 
 *grado: 4 grupo:C
 */
public class listaCola {
    private int tamanio;
    private nodo frente; // Primer nodo, es el próximo en salir
    private nodo fin; // Último nodo, ahí entran los nuevos

    public listaCola()
    {
       tamanio = 0;
       frente = null;
       fin = null;
    }

    /**
     * @return the tamanio
     */
    public int getTamanio() {
        return tamanio;
    }

    // Verifica si la cola no contiene nodos
    public boolean isEmpty()
    {
        if(frente != null)
        {
            return false;
        }
        return true;
    }

    // Agrega un nodo al final de la cola
    public void enqueue(int valor)
    {
        nodo nuevo = new nodo(valor);

        if(isEmpty())
        {
            frente = nuevo; // Si está vacía, el nuevo también es el frente
        }
        else
        {
            fin.setSiguiente(nuevo); // Conecta el último nodo con el nuevo
        }

        fin = nuevo; // El nuevo nodo se convierte en el final
        tamanio++;
    }

    // Quita el nodo del frente y devuelve su valor
    public int dequeue()
    {
        // No permite sacar elementos cuando la cola está vacía
        if(isEmpty())
        {
            throw new IllegalStateException("La cola esta vacia...");
        }

        nodo aux = frente; // Guarda el nodo del frente
        int res = aux.getDato(); // Guarda el valor antes de quitarlo

        frente = frente.getSiguiente(); // El siguiente nodo pasa a ser el frente
        aux.setSiguiente(null); // Desconecta el nodo quitado de la cola

        // Si la cola quedó vacía, el final también vuelve a null
        if(frente == null)
        {
            fin = null;
        }

        tamanio--;
        return res;
    }

    // Consulta el valor del frente sin quitarlo
    public int peek()
    {
        // No hay frente que consultar si la cola está vacía
        if(isEmpty())
        {
            throw new IllegalStateException("La cola esta vacia...");
        }

        return frente.getDato();
    }

    // Busca un valor recorriendo la cola desde el frente
    public boolean buscar(int valor)
    {
        nodo aux = frente; // Comienza desde el frente

        while(aux != null)
        {
            if(aux.getDato() == valor)
            {
                return true; // El valor fue encontrado
            }

            aux = aux.getSiguiente(); // Avanza al siguiente nodo
        }

        return false; // Terminó el recorrido sin encontrarlo
    }

    public String toString()
    {
        String respuesta = "FRENTE->";
        nodo aux = frente; // Comienza desde el frente

        // Recorre la cola para construir su representación
        while(aux != null)
        {
            respuesta = respuesta + "[" + aux.getDato() + "]->";
            aux = aux.getSiguiente();
        }

        respuesta = respuesta + "NULL";
        return respuesta;
    }
}
