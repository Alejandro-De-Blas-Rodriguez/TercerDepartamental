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
        int opMostrarCalif = 2 + numMaterias;
        int opMostrarProm = 3 + numMaterias;
        int opOrdenar = 4 + numMaterias;
        int opSalir = 5 + numMaterias;
        int opcion;

        do {
            mostrarMenu(materias, opMostrarCalif, opMostrarProm, opOrdenar, opSalir);
            System.out.println("Selecciona una opcion:");
            opcion = sc.nextInt();
            sc.nextLine();

            if (opcion == 1) {
                capturarAlumnos(sc, alumnos);
            } else if (opcion >= 2 && opcion < opMostrarCalif) {
                capturarCalificaciones(sc, alumnos, materias, calificaciones, opcion - 2);
            } else if (opcion == opMostrarCalif) {
                mostrarCalificaciones(alumnos, materias, calificaciones);
            } else if (opcion == opMostrarProm) {
                calcularPromedios(calificaciones, promedios);
                mostrarPromedios(alumnos, promedios);
            } else if (opcion == opOrdenar) {
                calcularPromedios(calificaciones, promedios);
                ordenarBurbuja(alumnos, calificaciones, promedios);
                mostrarOrdenados(alumnos, materias, calificaciones, promedios);
            }
        } while (opcion != opSalir);

    }

    private static void mostrarMenu(String[] materias, int opMostrarCalif, int opMostrarProm, int opOrdenar, int opSalir) {
        System.out.println("1. Capturar alumnos");
        for (int i = 0; i < materias.length; i++) {
            System.out.println((2 + i) + ". Capturar calificaciones de " + materias[i]);
        }
        System.out.println(opMostrarCalif + ". Mostrar calificaciones");
        System.out.println(opMostrarProm + ". Mostrar promedios por alumno");
        System.out.println(opOrdenar + ". Ordenar alumnos por promedio");
        System.out.println(opSalir + ". Salir");
    }
    public static void capturarAlumnos(Scanner sc, String[] alumnos) {
        for (int i = 0; i < alumnos.length; i++) {
            System.out.println("Nombre del alumno " + (i + 1) + ":");
            alumnos[i] = sc.nextLine();
        }
        System.out.println("Alumnos Registrados correctamente");
    }
    public static void capturarCalificaciones(Scanner sc, String[] alumnos, String[] materias, double[][] calificaciones, int col) {
        System.out.println("====================================");
        System.out.println("Calificaciones de " + materias[col]);
        System.out.println("====================================");
        for (int i = 0; i < alumnos.length; i++) {
            System.out.println("Calificacion de " + alumnos[i] + ":");
            calificaciones[i][col] = sc.nextDouble();
        }
    }
    public static void mostrarCalificaciones(String[] alumnos, String[] materias, double[][] calificaciones) {
        for (int i = 0; i < alumnos.length; i++) {
            System.out.println("Alumno: " + alumnos[i]);
            for (int j = 0; j < materias.length; j++) {
                System.out.println(materias[j] + ": " + calificaciones[i][j]);
            }
        }
    }
    public static void calcularPromedios(double[][] calificaciones, double[] promedios) {
        for (int i = 0; i < calificaciones.length; i++) {
            double suma = 0;
            for (int j = 0; j < calificaciones[i].length; j++) {
                suma += calificaciones[i][j];
            }
            promedios[i] = suma / calificaciones[i].length;
        }
    }
    public static void mostrarPromedios(String[] alumnos, double[] promedios) {
        for (int i = 0; i < alumnos.length; i++) {
            System.out.println(alumnos[i] + ": " + promedios[i]);
        }
    }
    public static void ordenarBurbuja(String[] alumnos, double[][] calificaciones, double[] promedios) {

    }
    public static void mostrarOrdenados(String[] alumnos, String[] materias, double[][] calificaciones, double[] promedios) {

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