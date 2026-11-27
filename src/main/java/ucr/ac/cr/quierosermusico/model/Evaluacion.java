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
public class Evaluacion {
    private ArrayList<Pregunta> preguntas;
    private int[] respuestas;
    private int indiceActual;
    private int puntaje;

    public Evaluacion(List<Pregunta> preguntas) {
        this.preguntas = new ArrayList<>(preguntas);
        this.respuestas = new int[preguntas.size()];
        java.util.Arrays.fill(respuestas, -1);
    }

    public Pregunta preguntaActual() {
        return preguntas.isEmpty() || indiceActual >= preguntas.size() ? null : preguntas.get(indiceActual);
    }

    public void responder(int opcion) {
        if (preguntaActual() == null) {
            return;
        }
        respuestas[indiceActual] = opcion;
    }

    public boolean siguientePregunta() {
        if (indiceActual + 1 < preguntas.size()) {
            indiceActual++;
            return true;
        }
        return false;
    }

    public int calcularPuntaje() {
        puntaje = 0;
        for (int i = 0; i < preguntas.size(); i++) {
            if (respuestas[i] >= 0 && preguntas.get(i).esCorrecta(respuestas[i])) {
                puntaje++;
            }
        }
        return puntaje;
    }

    public ArrayList<Pregunta> obtenerFalladas() {
        ArrayList<Pregunta> falladas = new ArrayList<>();
        for (int i = 0; i < preguntas.size(); i++) {
            if (respuestas[i] < 0 || !preguntas.get(i).esCorrecta(respuestas[i])) {
                falladas.add(preguntas.get(i));
            }
        }
        return falladas;
    }

    public int getIndiceActual() {
        return indiceActual;
    }

    public int getTotalPreguntas() {
        return preguntas.size();
    }

    public int getRespuesta(int indice) {
        return respuestas[indice];
    }

    public int getPuntaje() {
        return puntaje;
    }

    public List<Pregunta> getPreguntas() {
        return List.copyOf(preguntas);
    }

    public static Evaluacion crearEvaluacionInicial() {
        List<Pregunta> p = new ArrayList<>();
        p.add(new Pregunta("¿Cuántas líneas tiene el pentagrama?",
                new String[]{"4", "5", "6", "7"}, 1, "El pentagrama tiene cinco líneas y cuatro espacios."));
        p.add(new Pregunta("¿Cuál es el orden correcto de las escala de do mayor?",
                new String[]{"Do, Re, Mi, Fa, Sol, La, Si", "Do, Mi, Re, Sol, Fa, Si, La", "La, Si, Do, Re, Mi, Fa, Sol"}, 0,
                "Las siete notas son Do, Re, Mi, Fa, Sol, La y Si."));
        p.add(new Pregunta("¿Qué unidad indica la velocidad del metrónomo?",
                new String[]{"Voltios", "BPM", "Metros", "Decibelios"}, 1, "BPM significa pulsos por minuto (Beats Per Minute)."));
        p.add(new Pregunta("En un compás de 4/4, ¿cuántos pulsos hay por compás?",
                new String[]{"2", "3", "4", "8"}, 2, "El numerador 4 indica cuatro pulsos por compás."));
        p.add(new Pregunta("¿Para qué sirve la clave al inicio del pentagrama?",
                new String[]{"Indicar la altura de las notas", "Indicar el volumen", "Marcar el final", "Afinar el instrumento"}, 0,
                "La clave permite identificar qué alturas representan las líneas y espacios."));
        p.add(new Pregunta("¿Cuál figura suele durar un pulso en la referencia básica de 4/4?",
                new String[]{"Redonda", "Blanca", "Negra", "Corchea"}, 2, "En esta referencia, la negra equivale a un pulso."));
        return new Evaluacion(p);
    }
}
