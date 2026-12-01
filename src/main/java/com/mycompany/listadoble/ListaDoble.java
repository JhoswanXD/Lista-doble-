/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.listadoble;
/**
 *
 * @author jhosw
 */
public class ListaDoble {
    private NodoD cabeza;
    private NodoD cola;
    private int tamanio;

    public ListaDoble() {
        cabeza = null;
        cola = null;
        tamanio = 0;
    }

    public boolean estaVacia() {
        return cabeza == null;
    }

    public int getTamanio() {
        return tamanio;
    }

    public void insertarAlInicio(int dato) {

        NodoD nuevo = new NodoD(dato);

        if (estaVacia()) {
            cabeza = nuevo;
            cola = nuevo;
        } else {
            nuevo.setSiguiente(cabeza);
            cabeza.setAnterior(nuevo);
            cabeza = nuevo;
        }

        tamanio++;
    }

    public void insertarAlFinal(int dato) {

        NodoD nuevo = new NodoD(dato);

        if (estaVacia()) {
            cabeza = nuevo;
            cola = nuevo;
        } else {
            cola.setSiguiente(nuevo);
            nuevo.setAnterior(cola);
            cola = nuevo;
        }

        tamanio++;
    }

    public void insertarEnPosicion(int pos, int dato) {

        if (pos <= 0 || pos > tamanio + 1) {
            throw new IllegalStateException(
                    "Posicion NO valida: " + pos);
        }

        if (pos == 1) {
            insertarAlInicio(dato);
            return;
        }

        if (pos == tamanio + 1) {
            insertarAlFinal(dato);
            return;
        }

        NodoD actual = obtenerNodo(pos);

        NodoD nuevo = new NodoD(dato);

        nuevo.setSiguiente(actual);
        nuevo.setAnterior(actual.getAnterior());

        actual.getAnterior().setSiguiente(nuevo);
        actual.setAnterior(nuevo);

        tamanio++;
    }

    public void insertarOrdenado(int dato) {

        NodoD nuevo = new NodoD(dato);

        if (estaVacia()) {
            cabeza = nuevo;
            cola = nuevo;
            tamanio++;
            return;
        }

        if (dato <= cabeza.getDato()) {

            nuevo.setSiguiente(cabeza);
            cabeza.setAnterior(nuevo);
            cabeza = nuevo;

            tamanio++;
            return;
        }

        if (dato >= cola.getDato()) {

            cola.setSiguiente(nuevo);
            nuevo.setAnterior(cola);
            cola = nuevo;

            tamanio++;
            return;
        }

        NodoD aux = cabeza;

        while (aux != null && aux.getDato() < dato) {
            aux = aux.getSiguiente();
        }

        nuevo.setSiguiente(aux);
        nuevo.setAnterior(aux.getAnterior());

        aux.getAnterior().setSiguiente(nuevo);
        aux.setAnterior(nuevo);

        tamanio++;
    }

    public boolean eliminarAlInicio() {

        if (estaVacia()) {
            return false;
        }

        if (cabeza == cola) {
            cabeza = null;
            cola = null;
        } else {
            cabeza = cabeza.getSiguiente();
            cabeza.setAnterior(null);
        }

        tamanio--;
        return true;
    }

    public boolean eliminarUltimo() {

        if (estaVacia()) {
            return false;
        }

        if (cabeza == cola) {
            cabeza = null;
            cola = null;
        } else {
            cola = cola.getAnterior();
            cola.setSiguiente(null);
        }

        tamanio--;

        return true;
    }

    public boolean eliminarPorValor(int x) {

        if (estaVacia()) {
            return false;
        }

        if (cabeza.getDato() == x) {
            return eliminarAlInicio();
        }

        if (cola.getDato() == x) {
            return eliminarUltimo();
        }

        NodoD aux = cabeza.getSiguiente();

        while (aux != null) {

            if (aux.getDato() == x) {

                aux.getAnterior().setSiguiente(aux.getSiguiente());
                aux.getSiguiente().setAnterior(aux.getAnterior());

                tamanio--;
                return true;
            }

            aux = aux.getSiguiente();
        }

        return false;
    }

    public int eliminarEnPosicion(int pos) {

        if (pos <= 0 || pos > tamanio) {
            throw new IllegalStateException(
                    "Posicion NO valida");
        }

        NodoD eliminado;

        if (pos == 1) {

            eliminado = cabeza;

            eliminarAlInicio();

            return eliminado.getDato();
        }

        if (pos == tamanio) {

            eliminado = cola;

            eliminarUltimo();

            return eliminado.getDato();
        }

        eliminado = obtenerNodo(pos);

        eliminado.getAnterior().setSiguiente(
                eliminado.getSiguiente());

        eliminado.getSiguiente().setAnterior(
                eliminado.getAnterior());

        tamanio--;

        return eliminado.getDato();
    }

    public boolean buscar(int dato) {

        NodoD aux = cabeza;

        while (aux != null) {

            if (aux.getDato() == dato) {
                return true;
            }

            aux = aux.getSiguiente();
        }

        return false;
    }

    public NodoD obtenerNodo(int pos) {

        if (pos <= 0 || pos > tamanio) {
            return null;
        }

        NodoD aux = cabeza;

        for (int i = 1; i < pos; i++) {
            aux = aux.getSiguiente();
        }

        return aux;
    }

    public void actualizar(int pos, int dato) {

        NodoD referencia = obtenerNodo(pos);

        if (referencia != null) {
            referencia.setDato(dato);
        }
    }

    public String toString() {

        String res = "";

        NodoD aux = cabeza;

        while (aux != null) {
            res += "[" + aux.getDato() + "]";
            aux = aux.getSiguiente();
        }

        res += "NULL";

        return res;
    }

    public String mostrarInverso() {

        String res = "";

        NodoD aux = cola;

        while (aux != null) {
            res += "[" + aux.getDato() + "]";
            aux = aux.getAnterior();
        }

        res += "NULL";

        return res;
    }
}
