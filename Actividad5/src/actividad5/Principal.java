/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package actividad5;

/**
 *
 * @author hugosf
 */
public class Principal {

    public static Alumno[] alumnos = new Alumno[5];
    public static int contador = 0;

    public static void main(String[] args) {

       
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new FormularioAlumno().setVisible(true);
            }
        });
    }
}
