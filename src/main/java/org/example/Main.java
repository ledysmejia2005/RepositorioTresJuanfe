package org.example;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        String verde="\u001B[32m";
        String rojo="\u001B[31M";
        String amarillo="u001B[33m";
        String azul="\u001B[34m";
        String purpura="\u001B[35m";
        String negro="\u001B[30m";


        System.out.println(verde+"*** FABRICA DE LICORES DE ANTIOQUIA\uD83C\uDF7B ***");
        System.out.println("*************************************");

        Scanner leerDato= new Scanner(System.in);

        System.out.println("BIENVENIDO:" );
        System.out.println(" Ingresa tu usuario\uD83D\uDE4D\u200D♀\uFE0F: ");
        String nombreUsuario=leerDato.nextLine();

        System.out.println("Ingresa tu contraseña\uD83D\uDD12: ");
        String contraseñaUsuario=leerDato.nextLine();

        System.out.println(amarillo+"El usuario ingresado fue: "+nombreUsuario);
        System.out.println(purpura+"La contraseña ingresada fue: "+contraseñaUsuario);


    }
}