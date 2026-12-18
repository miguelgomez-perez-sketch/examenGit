/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.examengit;

/**
 *
 * @author Jorge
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
}
