/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.examengit;

/**
 *
 * @author Miguel
 */
public class Dron {
    // atributos de la clase dron
    int altura;
    int bateria;
    boolean enVuelo;

    // constructores
    Dron() {
        altura = 0;
        bateria = 100;
        enVuelo = false;
    }

    Dron(int altura, int bateria, boolean enVuelo) {
        this.altura = altura;
        this.bateria = bateria;
        this.enVuelo = enVuelo;
    }
    
    // ahora vamos a crear los metodos de la clase
    // en este caso subir, bajar y despegar el dron
    int subir() {
        if (bateria > 0 && enVuelo) {
            if (altura + 10 <= 120) {
                altura = altura + 10;
            } else {
                altura = 120;
            }
            bateria = bateria - 5;
        }
        return altura;
    }

    int bajar() {
        if (enVuelo) {
            if (altura - 10 >= 0) {
                altura = altura - 10;
            } else {
                altura = 0;
            }
        }
        return altura;
    }

    boolean despegar() {
        if (bateria >= 10) {
            enVuelo = true;
            altura = 5;
        }
        return enVuelo;
    }
    
    void mostrarEstado() {
        System.out.println("DRON -> Altura: " + altura + " m | Batería: " + bateria + "% | En vuelo: " + enVuelo);
    }
}
