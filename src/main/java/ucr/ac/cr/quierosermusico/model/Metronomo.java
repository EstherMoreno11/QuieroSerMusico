/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ucr.ac.cr.quierosermusico.model;

import javax.sound.midi.*;
import javax.swing.Timer;

/**
 *
 * @author Usuario
 */
public class Metronomo implements Reproducible {

    private int bpm;
    private boolean activo;
    private Timer hilo;
    private Synthesizer sintetizador;
    private MidiChannel canal;

    public Metronomo(int bpm) {
        setBpm(bpm);
    }

    public int getBpm() {
        return bpm;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setBpm(int bpm) {
        if (bpm < 30 || bpm > 240) {
            throw new IllegalArgumentException("El BPM debe estar entre 30 y 240.");
        }
        this.bpm = bpm;
        if (activo) {
            detener();
            try {
                reproducir();
            } catch (AudioNoDisponibleException ignored) {
            }
        }
    }

    @Override
    public void reproducir() throws AudioNoDisponibleException {
        try {
            if (sintetizador == null || !sintetizador.isOpen()) {
                sintetizador = MidiSystem.getSynthesizer();
                sintetizador.open();
                canal = sintetizador.getChannels()[0];
            }
            detener();
            hilo = new Timer(60000 / bpm, e -> {
                canal.noteOn(metronomeNote(), 105);
                Timer apagar = new Timer(100, ev -> canal.noteOff(metronomeNote()));
                apagar.setRepeats(false);
                apagar.start();
            });
            hilo.setRepeats(true);
            activo = true;
            hilo.start();
        } catch (MidiUnavailableException | RuntimeException e) {
            throw new AudioNoDisponibleException("No fue posible iniciar el metrónomo: " + e.getMessage());
        }
    }

    private int metronomeNote() {
        return 76;
    }

    @Override
    public void detener() {
        if (hilo != null) {
            hilo.stop();
            hilo = null;
        }
        activo = false;
        if (canal != null) {
            canal.allNotesOff();
        }
    }
}
