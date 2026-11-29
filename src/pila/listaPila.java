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
public class listaPila {
    private int tamanio;
    private nodo cabeza; // La cabeza es el tope de la pila

    public listaPila()
    {
       tamanio = 0;
       cabeza = null;
    }

    /**
     * @return the tamanio
     */
    public int getTamanio() {
        return tamanio;
    }

    // Verifica si la pila no contiene nodos
    public boolean isEmpty()
    {
        if(cabeza !=null)
        {
            return false;
        }
        return true;
    }

    // Agrega un nodo en el tope de la pila
    public void push(int valor)
    {
        nodo nuevo = new nodo(valor);

        // Si no está vacía, el nuevo nodo apunta al tope actual
        if(!isEmpty())
        {
            nuevo.setSiguiente(cabeza);
        }

        cabeza = nuevo; // El nuevo nodo se convierte en el tope
        tamanio++;
    }

    // Quita el nodo del tope y devuelve su valor
    public int pop()
    {
        // No permite sacar elementos cuando la pila está vacía
        if(isEmpty())
        {
            throw new IllegalStateException("La pila esta vacia...");
        }

        nodo aux = cabeza; // Guarda el nodo del tope
        int res = aux.getDato(); // Guarda el valor antes de quitarlo

        cabeza = cabeza.getSiguiente(); // El siguiente nodo pasa a ser el tope
        aux.setSiguiente(null); // Desconecta el nodo quitado de la pila

        tamanio--;
        return res;
    }

    // Consulta el valor del tope sin quitarlo
    public int peek()
    {
        // No hay tope que consultar si la pila está vacía
        if(isEmpty())
        {
            throw new IllegalStateException("La pila esta vacia...");
        }

        return cabeza.getDato();
    }

    // Busca un valor recorriendo la pila desde el tope
    public boolean buscar(int valor)
    {
        nodo aux = cabeza; // Comienza desde el tope

        while(aux != null)
        {
            if(aux.getDato() == valor)
            {
                return true; // El valor fue encontrado
            }

            aux = aux.getSiguiente(); // Baja al siguiente nodo
        }

        return false; // Terminó el recorrido sin encontrarlo
    }

    public String toString()
    {
        String respuesta = "TOPE->";
        nodo aux = cabeza; // Comienza desde el tope

        // Recorre la pila para construir su representación
        while(aux != null)
        {
            respuesta = respuesta + "[" + aux.getDato() + "]->";
            aux = aux.getSiguiente();
        }

        respuesta = respuesta + "NULL";
        return respuesta;
    }
}
