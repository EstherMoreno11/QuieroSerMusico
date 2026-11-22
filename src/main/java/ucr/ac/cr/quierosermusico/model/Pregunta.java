/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ucr.ac.cr.quierosermusico.model;

/**
 *
 * @author Usuario
 */

public class Pregunta {

    private String enunciado;
    private String[] opciones;
    private int indiceCorrecto;
    private String retroalimentacion;

    public Pregunta(String enunciado, String[] opciones, int indiceCorrecto, String retroalimentacion) {
        if (opciones == null || opciones.length < 2) {
            throw new IllegalArgumentException("Se requieren al menos dos opciones.");
        }
        if (indiceCorrecto < 0 || indiceCorrecto >= opciones.length) {
            throw new IllegalArgumentException("Índice correcto inválido.");
        }
        this.enunciado = enunciado;
        this.opciones = opciones.clone();
        this.indiceCorrecto = indiceCorrecto;
        this.retroalimentacion = retroalimentacion;
    }

    public boolean esCorrecta(int opcion) {
        return opcion == indiceCorrecto;
    }

    public String getEnunciado() {
        return enunciado;
    }

    public String[] getOpciones() {
        return opciones.clone();
    }

    public int getIndiceCorrecto() {
        return indiceCorrecto;
    }

    public String getRetroalimentacion() {
        return retroalimentacion;
    }
}
