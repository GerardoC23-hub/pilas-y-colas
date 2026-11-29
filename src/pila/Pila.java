/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pila;

/**
 *
 * @author gerardo cruz hernández 
 *grado: 4 grupo:C
 */
public class Pila {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        listaPila pila = new listaPila();

        // 1. PUSH (APILAR)
        System.out.println("PUSH");
        pila.push(10);
        pila.push(20);
        pila.push(30);

        System.out.println("Resultado: " + pila);
        System.out.println("Tamaño: " + pila.getTamanio());


        // 2. PEEK (CONSULTAR TOPE)
        System.out.println("PEEK");
        System.out.println("Tope: " + pila.peek());

        System.out.println("Resultado: " + pila);
        System.out.println("Tamaño: " + pila.getTamanio());


        // 3. POP (DESAPILAR)
        System.out.println("POP");
        System.out.println("Valor quitado: " + pila.pop());

        System.out.println("Resultado: " + pila);
        System.out.println("Tamaño: " + pila.getTamanio());


        // 4. BUSCAR
        System.out.println("BUSCAR");
        System.out.println("Buscar 10: " + pila.buscar(10));
        System.out.println("Buscar 30: " + pila.buscar(30));


        // 5. VACIAR LA PILA
        System.out.println("VACIAR LA PILA");
        while(!pila.isEmpty())
        {
            System.out.println("Valor quitado: " + pila.pop());
        }

        System.out.println("Resultado: " + pila);
        System.out.println("Esta vacia: " + pila.isEmpty());


        // COLA
        listaCola cola = new listaCola();

        // 6. ENQUEUE (ENCOLAR)
        System.out.println("ENQUEUE");
        cola.enqueue(10);
        cola.enqueue(20);
        cola.enqueue(30);

        System.out.println("Resultado: " + cola);
        System.out.println("Tamaño: " + cola.getTamanio());


        // 7. PEEK (CONSULTAR FRENTE)
        System.out.println("PEEK COLA");
        System.out.println("Frente: " + cola.peek());

        System.out.println("Resultado: " + cola);
        System.out.println("Tamaño: " + cola.getTamanio());


        // 8. DEQUEUE (DESENCOLAR)
        System.out.println("DEQUEUE");
        System.out.println("Valor quitado: " + cola.dequeue());

        System.out.println("Resultado: " + cola);
        System.out.println("Tamaño: " + cola.getTamanio());


        // 9. BUSCAR EN LA COLA
        System.out.println("BUSCAR EN LA COLA");
        System.out.println("Buscar 10: " + cola.buscar(10));
        System.out.println("Buscar 30: " + cola.buscar(30));


        // 10. VACIAR LA COLA
        System.out.println("VACIAR LA COLA");
        while(!cola.isEmpty())
        {
            System.out.println("Valor quitado: " + cola.dequeue());
        }

        System.out.println("Resultado: " + cola);
        System.out.println("Esta vacia: " + cola.isEmpty());
    }

}
