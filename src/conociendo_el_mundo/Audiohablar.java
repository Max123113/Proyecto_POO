/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package conociendo_el_mundo;

/**
 *
 * @author mecha
 */
public class Audiohablar {
    private static Textohabla instancia = new Textohabla();

    public static void hablar(String texto) {
        instancia.hablar(texto);
    }
}

