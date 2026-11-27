/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ucr.ac.cr.quierosermusico.model;

import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author Usuario
 */
public class Libro {
    private String titulo;
    private ArrayList<Pagina> paginas = new ArrayList<>();
    private int indiceActual;

    public Libro(String titulo) {
        this.titulo = titulo;
    }

    public String getTitulo() {
        return titulo;
    }

    public void agregarPagina(Pagina pagina) {
        if (pagina != null) {
            paginas.add(pagina);
        }
    }

    public Pagina paginaActual() {
        return paginas.isEmpty() ? null : paginas.get(indiceActual);
    }

    public boolean siguiente() {
        if (indiceActual + 1 < paginas.size()) {
            indiceActual++;
            return true;
        }
        return false;
    }

    public boolean anterior() {
        if (indiceActual > 0) {
            indiceActual--;
            return true;
        }
        return false;
    }

    public boolean haySiguiente() {
        return indiceActual + 1 < paginas.size();
    }

    public boolean hayAnterior() {
        return indiceActual > 0;
    }

    public int getCantidadPaginas() {
        return paginas.size();
    }

    public void reiniciar() {
        indiceActual = 0;
    }

    public List<Pagina> getPaginas() {
        return List.copyOf(paginas);
    }

    public static Libro crearLibroInicial() {
        Libro libro = new Libro("Quiero ser músico");
        libro.agregarPagina(new PaginaConcepto(1, "¿Qué es la música?",
                "La música es un arte que organiza sonidos y silencios a través del tiempo. \n Sus elementos principales incluyen ritmo, melodía y armonía.",
                "\nUna canción combina una melodía que podemos tararear con un ritmo que marca su movimiento."));
        libro.agregarPagina(new PaginaConcepto(2, "El pentagrama",
                "El pentagrama está formado por cinco líneas y cuatro espacios. \n Las notas se escriben sobre las líneas o dentro de los espacios. \nSe cuentan de abajo hacia arriba.",
                "En clave de sol, las líneas corresponden a Mi, Sol, Si, Re y Fa."));
        libro.agregarPagina(new PaginaConcepto(3, "Las siete notas",
                "Los nombres de las notas musicales son: \nDo, Re, Mi, Fa, Sol, La y Si. \nDespués de Si, la secuencia vuelve a Do en una octava más aguda.",
                "Do – Re – Mi – Fa – Sol – La – Si – Do."));
        libro.agregarPagina(new PaginaSonido(4, "Escucha las notas",
                "Cada nota tiene una altura o frecuencia determinada. \nEscucharlas ayuda a reconocer sus diferencias. \nPulsa los botones para escuchar cada uno.",
                new NotaMusical[]{
                    new NotaMusical("Do", 261.63, 60), new NotaMusical("Re", 293.66, 62),
                    new NotaMusical("Mi", 329.63, 64), new NotaMusical("Fa", 349.23, 65),
                    new NotaMusical("Sol", 392.00, 67), new NotaMusical("La", 440.00, 69),
                    new NotaMusical("Si", 493.88, 71)
                }));
        libro.agregarPagina(new PaginaPartitura(5, "Ritmo y figuras musicales",
                "Las figuras musicales indican la duración de los sonidos. \nComo referencia básica, una redonda suele durar cuatro pulsos, una blanca dos,\nuna negra uno y una corchea medio pulso, en un compás de 4/4.",
                ""));
        libro.agregarPagina(new PaginaConcepto(6, "El compás y el metrónomo",
                "El compás organiza los pulsos en grupos regulares. \nLa indicación 4/4 señala cuatro pulsos por compás. \nEl metrónomo produce pulsos constantes y su velocidad se mide en BPM (pulsos por minuto).",
                "A 60 BPM se escucha un pulso por segundo. \nPrueba el metrónomo y cambia su velocidad."));
        libro.agregarPagina(new PaginaConcepto(7, "Las claves y las escalas",
                "La clave se coloca al inicio del pentagrama y ayuda a \nidentificar la altura de las notas. \nLa clave de sol se usa comúnmente para registros agudos. \nUna escala es una sucesión ordenada de notas.",
                "\nLa escala de Do mayor usa las notas Do, Re, Mi, Fa, Sol, La y Si."));
        return libro;
    }

    
    
    
}
