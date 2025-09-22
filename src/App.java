/*
 * Titulo: Evaluar Proposicion
 * Descripcion: Un programa que evalua proposiciones logicas
 * 
 * Proposiciones a evaluar:
 * p /\ ~q v (r v q)
 * ~(p v q) /\ (~p v r)
 * 
 * @autor: Jared Eliezer Baldenegro Gomez
 * Materia: Matematicas Discretas
 * Profesor: Victor Manuel Bátiz Beltrán 
 * Fecha: 19-09-2025
 */

public class App {
    public static void main(String[] args) throws Exception {
        //boolean p = true;  // Valor de verdad de la proposicion p
        //boolean q = true; // Valor de verdad de la proposicion q
        //boolean r = true;  // Valor de verdad de la proposicion r
        boolean[] valores = {true, false}; // Valores de verdad posibles

         // Crear una instancia de la clase Logica

        Logica logica = new Logica();

        System.out.println("Este programa evalua las proposiciones logicas dadas p, q y r \n");
        System.out.println("----------------------------------\n");
        System.out.println("p /\\ ~q v (r v q) \n");
        System.out.println("Tabla de verdad:");
        System.out.println("p\t |q\t | r\t | ~q\t | p /\\ ~q\t | r V q\t | p /\\ ~q V (r v q)");
        System.out.println("---------------------------------------------------------");


        // Evaluar la proposicion p /\ ~q v (r v q)
    
        for ( boolean p : valores) {
            for (boolean q : valores) {
                for (boolean r : valores) {
                    System.out.printf("%b\t |%b\t |%b\t |%b\t |%b\t\t |%b\t\t |%b\n", p, q, r, logica.negacion(q), logica.conjuncion(p, logica.negacion(q)), logica.disyuncionDebil(r, q), logica.disyuncionDebil(logica.conjuncion(p, logica.negacion(q)), logica.disyuncionDebil(r, q)));
                }
            }
        }
        System.out.println("\n----------------------------------\n");
        
        System.out.println("~(p v q) /\\ (~p v r) \n");
        System.out.println("Tabla de verdad:");
        System.out.println("p\t |q\t |r\t |~p\t |p V q\t |~(p V q)\t |~p V r\t |~(p v q) /\\ (~p v r)");

        System.out.println("---------------------------------------------------------");

        for ( boolean p : valores) {
            for (boolean q : valores) {
                for (boolean r : valores) {
                    System.out.printf("%b\t |%b\t |%b\t |%b\t |%b\t |%b\t\t |%b\t\t |%b\n", p, q, r, logica.negacion(p), logica.disyuncionDebil(p, q), logica.negacion(logica.disyuncionDebil(p, q)), logica.disyuncionDebil(logica.negacion(p), r), logica.conjuncion(logica.negacion(logica.disyuncionDebil(p, q)), logica.disyuncionDebil(logica.negacion(p), r)));
                }
            }
        }
        System.out.println("\n-------------------------------------------------------------------------------------------------\n");

    }
}
