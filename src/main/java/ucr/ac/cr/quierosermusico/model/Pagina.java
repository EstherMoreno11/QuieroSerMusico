/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ucr.ac.cr.quierosermusico.model;

/**
 *
 * @author Usuario
 */
public abstract class Pagina {

    private int numero;
    private String titulo;
    private String texto;

    protected Pagina(int numero, String titulo, String texto) {
        this.numero = numero;
        this.titulo = titulo;
        this.texto = texto;
    }

    public int getNumero() {
        return numero;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getTexto() {
        return texto;
    }

    public abstract String obtenerContenidoFormateado();
}

