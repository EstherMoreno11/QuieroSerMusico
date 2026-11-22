/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ucr.ac.cr.quierosermusico.model;

/**
 *
 * @author Usuario
 */
public class PaginaPartitura extends Pagina {

    private String rutaImagen;

    public PaginaPartitura(int numero, String titulo, String texto, String rutaImagen) {
        super(numero, titulo, texto);
        this.rutaImagen = rutaImagen;
    }

    public String getRutaImagen() {
        return rutaImagen;
    }

    public String obtenerContenidoFormateado() {
        return getTexto() + (rutaImagen == null || rutaImagen.isBlank() ? "" : "\\n\\nRecurso visual: " + rutaImagen);
    }
}
