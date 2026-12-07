package org.deblas;
import java.util.Scanner;
public class TercerDepartamental {
    public static void main(String[] args) {
        presentacion();
        Scanner sc = new Scanner(System.in);
        System.out.println("========================================");
        System.out.println("CONFIGURACIÓN DEL SISTEMA");
        System.out.println("========================================");
        System.out.println("Numero de alumnos:");
        int numAlumnos = sc.nextInt();
        System.out.println("Numero de materias:");
        int numMaterias = sc.nextInt();
        sc.nextLine();
        String[] alumnos = new String[numAlumnos];
        String[] materias = new String[numMaterias];
        double[][] calificaciones = new double[numAlumnos][numMaterias];
        double[] promedios = new double[numAlumnos];
        for (int i = 0; i < materias.length; i++) {
            System.out.println("Nombre de la materia " + (i + 1));
            materias[i] = sc.nextLine();
        }
        System.out.println("Configuración realizada correctamente.");
        System.out.println("========================================");

    }
    public static void presentacion(){
        System.out.println("========================================");
        System.out.println("Tercer Examen Departamental");
        System.out.println("========================================");
        System.out.println("Alumno : Alejandro De Blas Rodriguez");
        System.out.println("Boleta : 2026090715");
        System.out.println("Grupo 3IIM10");
        System.out.println("Proyecto: Sistema de controL de calificaciones escolares");
        System.out.println("========================================");
    }

}