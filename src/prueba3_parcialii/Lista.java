/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package prueba3_parcialii;

/**
 *
 * @author najma
 */
public class Lista {
    
    private Nodo inicio = null;
    private int size = 0;
    
    public boolean isEmpty() {
        return inicio == null;
    }
    
    public void add(Nodo obj) {
        if(obj == null)
            return;
        if(isEmpty()) {
            inicio = obj;
        } else {
            Nodo tmp = inicio;
            while(tmp.sigte != null) {
                tmp = tmp.sigte;
            }
            tmp.sigte = obj;
        }
        size++;
    }
    
    public void add(int index, Nodo obj) throws IndexOutOfBoundsException {
        if(obj == null) {
            return;
        }
        
        if(index < 0 || index > size) {
            throw new IndexOutOfBoundsException("Indice fuera de rango: " + index);
        }
        
        if(index == 0) {
            obj.sigte = inicio;
            inicio = obj;
            size++;
            return;
        }
        
        Nodo tmp = inicio;
        int contador = 0;
        
        while(contador < index - 1) {
            tmp = tmp.sigte;
            contador++;
        }
        
        obj.sigte = tmp.sigte;
        tmp.sigte = obj;
        size++;
    }
    
    public boolean remove(int code) {
        if(isEmpty()) {
            return false;
        }
        
        if(inicio.codigo == code) {
            inicio = inicio.sigte;
            size--;
            return true;
        }
        
        Nodo tmp = inicio;
        while(tmp.sigte != null) {
            if(tmp.sigte.codigo == code) {
                tmp.sigte = tmp.sigte.sigte;
                size--;
                return true;
            }
            tmp = tmp.sigte;
        }
        
        return false;
    }
    
    public void print() {
        Nodo tmp = inicio;
        while(tmp != null) {
            System.out.println(tmp);
            tmp = tmp.sigte;
        }
    }
    
    public Nodo get(int code) {
        Nodo tmp = inicio;
        while(tmp != null) {
            if(tmp.codigo == code)
                return tmp;
            tmp = tmp.sigte;
        }
        return null;
    }
    
    public int size() {
        return size;
    }
}