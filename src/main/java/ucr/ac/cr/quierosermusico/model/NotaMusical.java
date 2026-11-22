/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ucr.ac.cr.quierosermusico.model;

import javax.sound.midi.*;

/**
 *
 * @author Usuario
 */
public class NotaMusical implements Reproducible {
    private String nombre;
    private double frecuencia;
    private int notaMidi;
    private Synthesizer sintetizador;
    private MidiChannel canal;

    public NotaMusical(String nombre, double frecuencia, int notaMidi) {
        this.nombre = nombre;
        this.frecuencia = frecuencia;
        this.notaMidi = notaMidi;
    }

    public String getNombre() {
        return nombre;
    }

    public double getFrecuencia() {
        return frecuencia;
    }

    public String getRutaAudio() {
        return "Sintetizador MIDI";
    }

    
    public void reproducir() throws AudioNoDisponibleException {
        try {
            if (sintetizador == null || !sintetizador.isOpen()) {
                sintetizador = MidiSystem.getSynthesizer();
                sintetizador.open();
                canal = sintetizador.getChannels()[0];
            }
            canal.noteOff(notaMidi);
            canal.noteOn(notaMidi, 90);
        } catch (MidiUnavailableException | RuntimeException e) {
            throw new AudioNoDisponibleException("No fue posible iniciar el audio MIDI: " + e.getMessage());
        }
    }

  
    public void detener() {
        if (canal != null) {
            canal.allNotesOff();
        }
    }
}

