/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ucr.ac.cr.quierosermusico.model;

/**
 *
 * @author Usuario
 */
public class PaginaSonido extends Pagina {

    private final NotaMusical[] notas;

    public PaginaSonido(int numero, String titulo, String texto, NotaMusical[] notas) {
        super(numero, titulo, texto);
        this.notas = notas;
    }

    public NotaMusical[] getNotas() {
        return notas.clone();
    }

    public String obtenerContenidoFormateado() {
        return getTexto() + "\\n\\nPuedes escuchar las notas musicales desde los botones de esta página.";
    }
}
