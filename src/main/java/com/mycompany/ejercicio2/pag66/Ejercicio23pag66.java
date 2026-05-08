/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ejercicio2.pag66;

import java.util.Scanner;
public class Ejercicio23pag66 {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        String marca;
        int modelo;
        int motor;
        int numeroPuertas;
        int cantidadAsientos;
        int velocidadMaxima;
        tipoCom tipoCombustible;
        tipoA tipoAutomovil;
        tipoColor color;
        int velocidadActual=0;
        
        System.out.println("Ingrese la marca:");
        marca = entrada.next();
        
        System.out.println("Ingrese el modelo:");
        modelo = entrada.nextInt();
        
        System.out.println("Ingrese el motor:");
        motor = entrada.nextInt();
        
        System.out.println("Ingrese el numero de puertas:");
        numeroPuertas = entrada.nextInt();
        
        System.out.println("Ingrese la cantidad de asientos:");
        cantidadAsientos = entrada.nextInt();
        
        System.out.println("Ingrese la velocidad maxima:");
        velocidadMaxima = entrada.nextInt();
        
        Automovil auto1 = new Automovil(marca,modelo,motor,tipoCom.DIESEL,tipoA.EJECUTIVO,numeroPuertas,cantidadAsientos,velocidadMaxima, tipoColor.NEGRO);
        auto1.imprimir();
        
        auto1.setVelocidadActual(100);
        System.out.println("Velocidad actual = " + auto1.velocidadActual);
        
        auto1.acelerar(20);
        System.out.println("Velocidad actual = " + auto1.velocidadActual);
        
        auto1.desacelerar(50);
        System.out.println("Velocidad actual = " + auto1.velocidadActual);
        
        auto1.frenar();
        System.out.println("Velocidad actual = " + auto1.velocidadActual);
    }
}
