/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ucr.ac.cr.quierosermusico.model;

/**
 *
 * @author Usuario
 */
public class PaginaConcepto extends Pagina {

    private String ejemplo;

    public PaginaConcepto(int numero, String titulo, String texto, String ejemplo) {
        super(numero, titulo, texto);
        this.ejemplo = ejemplo;
    }

    public String getEjemplo() {
        return ejemplo;
    }

    
    public String obtenerContenidoFormateado() {
        return getTexto() + "\\n\\nEjemplo:\\n" + ejemplo;
    }
}
