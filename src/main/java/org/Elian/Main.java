package org.Elian;

import java.util.Scanner;
public class Main {
    static String[] alumnos;
    static int numalumnos;
    static int numMaterias;
    static String[] materias;
    static double[][] calificaciones;
    static double[] promedios;

    public static void main(String[] args) {
        mostrarEncabezado();
        configuraciondelsistema();
        mostrarMenu();


    }

    public static void mostrarEncabezado() {
        System.out.println("==================================================");
        System.out.println("            TERCER EXAMEN DEPARTAMENTAL");
        System.out.println("==================================================");
        System.out.println("Alumno: Parra Mendoza Diego Elian");
        System.out.println("Boleta: 2026090078");
        System.out.println("Grupo: 3IM10");
        System.out.println("Proyecto: Sistema de control de calificaciones escolares");
        System.out.println("==================================================");
    }

    public static void configuraciondelsistema() {
        Scanner sc = new Scanner(System.in);
        System.out.println("==================================================");
        System.out.println("            CONFIGURACION DEL SISEMA");
        System.out.println("==================================================");
        System.out.print("Número de alumnos: ");
        numalumnos = sc.nextInt();
        if (numalumnos <= 0) {
            System.out.println("El número de alumnos debe ser mayor que cero.");
        }
        while (numalumnos <= 0) ;
        {
            System.out.print("Número de materias: ");
            numMaterias = sc.nextInt();
            if (numMaterias <= 0) {
                System.out.println("El número de materias debe ser mayor que cero.");
            }
            while (numMaterias <= 0) ;
            alumnos = new String[numalumnos];
            materias = new String[numMaterias];
            calificaciones = new double[numalumnos][numMaterias];
            promedios = new double[numalumnos];

            for (int i = 0; i < numalumnos; i++) {
                alumnos[i] = "Sin nombre " + (i + 1);
            }

            System.out.println();
            sc.nextLine();
            for (int j = 0; j < numMaterias; j++) {
                System.out.print("Nombre de la materia " + (j + 1) + ": ");
                materias[j] = sc.nextLine();

            }

            System.out.println("Configuración realizada correctamente.");
            System.out.println("==================================================");
        }



    }
    public static void mostrarMenu() {
        System.out.println("==================================================");
        System.out.println("             SISTEMA DE CALIFICACIONES");
        System.out.println("==================================================");
        System.out.println("1. Capturar alumnos");

        int numopcion = 2;
        for (int j = 0; j < numMaterias; j++) {
            System.out.println(numopcion + ". Capturar calificaciones de " + materias[j]);
            numopcion++;
        }

        System.out.println(numopcion + ". Mostrar calificaciones");
        numopcion++;
        System.out.println(numopcion + ". Mostrar promedios por alumno");
        numopcion++;
        System.out.println(numopcion + ". Ordenar alumnos por promedio");
        numopcion++;
        System.out.println(numopcion + ". Salir");
        System.out.println("==================================================");
    }
}