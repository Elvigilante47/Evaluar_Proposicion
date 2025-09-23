/*
 * Titulo: Logica
 * Descripcion: Un programa que contiene metodos de operaciones logicas
 * 
 * @autor: Jared Eliezer Baldenegro Gomez
 * Materia: Matematicas Discretas
 * Profesor: Victor Manuel Bátiz Beltrán 
 * Fecha: 19-09-2025
 */
public class Logica {

    /* Metodo para la operacion Conjunción (AND)
     * Significado: TRUE si ambos operandos son verdaderos
     * Tabla:
     * P | Q | P ∧ Q
     * --------------
     * V | V |   V
     * V | F |   F
     * F | V |   F
     * F | F |   F
    */
    public boolean conjuncion(boolean p, boolean q) {
        return p && q;
    }

    /* Metodo para la operacion Disyunción debil (OR) 
     * Significado: TRUE si al menos uno de los operandos es verdadero
     * Tabla:
     * P | Q | P ∨ Q
     * --------------
     * V | V |   V
     * V | F |   V
     * F | V |   V
     * F | F |   F
    */
    public boolean disyuncionDebil(boolean p, boolean q) {
        return p || q;
    }

    /* Metodo para la operacion Disyunción exclusiva (XOR) 
     * Significado: TRUE si exactamente uno de los operandos es verdadero, pero no ambos
     * Tabla:
     * P | Q | P ⊕ Q
     * --------------
     * V | V |   F
     * V | F |   V
     * F | V |   V
     * F | F |   F
    */
    public boolean disyuncionExclusiva(boolean p, boolean q) {
        return p ^ q;
    }

    /* Metodo para la operacion Negacion (NOT)
     * Significado: Invierte el valor de verdad del operando
     * TRUE -> FALSE, FALSE -> TRUE
     * Tabla:
     * P | ~P
     * ---------
     * V |  F
     * F |  V 
     */
    public boolean negacion(boolean p) {
        return !p;
    }

    /* Metodo para la operacion Implicacion (->)
     * Significado: "Si P entonces Q" es FALSE solo si P es TRUE y Q es FALSE
     * Tabla:
     * P | Q | P -> Q
     * --------------
     * V | V |   V
     * V | F |   F
     * F | V |   V
     * F | F |   V
    */
    public boolean implicacion(boolean p, boolean q) {
        return !p || q;
    }

    /* Metodo para la operacion Doble Implicacion (<->)
     * Significado: TRUE si ambos operandos tienen el mismo valor de verdad
     * FALSE si tienen valores de verdad diferentes
     * Tabla:
     * P | Q | P <-> Q
     * --------------
     * V | V |   V
     * V | F |   F
     * F | V |   F
     * F | F |   V 
     */
    public boolean dobleImplicacion(boolean p, boolean q) {
        return p == q;
    }

    /* Metodo para la operacion NOR (NOT OR) 
     * Significado: TRUE solo si ambos operandos son FALSE}
     * Tabla:
     * P | Q | P ↓ Q
     * --------------
     * V | V |   F
     * V | F |   F
     * F | V |   F
     * F | F |   V
    */
    public boolean nor(boolean p, boolean q) {
        return !(p || q);
    }

    /* Metodo para la operacion NAND (NOT AND) 
     * Significado: TRUE si al menos uno de los operandos es FALSE
     * Tabla:
     * P | Q | P ↑ Q
     * --------------
     * V | V |   F
     * V | F |   V
     * F | V |   V
     * F | F |   V
    */
    public boolean nand(boolean p, boolean q) {
        return !(p && q);
    }

    /* Metodo para la operacion Negación exclusiva (XNOR) 
     * Significado: TRUE si ambos operandos tienen el mismo valor de verdad
     * FALSE si tienen valores de verdad diferentes
     * Tabla:
     * P | Q | P XNOR Q
     * --------------
     * V | V |   V
     * V | F |   F
     * F | V |   F
     * F | F |   V
    */
    public boolean xnor(boolean p, boolean q) {
        return p == q;
    }

}


