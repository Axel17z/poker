/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author 3430
 */
public class Nodo {
    
    public Carta valor;
    public Nodo siguiente;
    
    public Nodo(Carta v, Nodo sig) {
        this.valor = v;
        this.siguiente = sig;
    }
    
    public Nodo(Carta v){
        this.valor = v;
        this.siguiente = null;
    }

    /**
     * @return the valor
     */
    public Carta getValor() {
        return valor;
    }

    /**
     * @param valor the valor to set
     */
    public void setValor(Carta valor) {
        this.valor = valor;
    }

    /**
     * @return the siguiente
     */
    public Nodo getSiguiente() {
        return siguiente;
    }

    /**
     * @param siguiente the siguiente to set
     */
    public void setSiguiente(Nodo siguiente) {
        this.siguiente = siguiente;
    }
    
    

    
}
