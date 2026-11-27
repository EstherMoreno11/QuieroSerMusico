/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ucr.ac.cr.quierosermusico.controller;

import ucr.ac.cr.quierosermusico.view.*;

/**
 *
 * @author Usuario
 */
public class ControladorPrincipal {

    private VentanaInicio inicio;
    private VentanaMenu menu;

    public void mostrarInicio() {
        inicio = new VentanaInicio(this::mostrarMenu, this::mostrarInformacion, () -> System.exit(0));
        inicio.setVisible(true);
    }

    public void mostrarInformacion() {
        inicio.setVisible(false);
        VentanaInformacion info = new VentanaInformacion(() -> inicio.setVisible(true));
        info.setDefaultCloseOperation(javax.swing.JFrame.DISPOSE_ON_CLOSE);
        info.setVisible(true);
    }

    public void mostrarMenu() {
        if (inicio != null) {
            inicio.setVisible(false);
        }
        menu = new VentanaMenu(this::iniciarLeccion, this::iniciarEvaluacion, () -> System.exit(0));
        menu.setVisible(true);
    }

    public void iniciarLeccion() {
        if (menu != null) {
            menu.setVisible(false);
        }
        new ControladorLeccion(this::volverMenu).iniciar();
    }

    public void iniciarEvaluacion() {
        if (menu != null) {
            menu.setVisible(false);
        }
        new ControladorEvaluacion(this::volverMenu).iniciar();
    }

    public void volverMenu() {
        if (menu != null) {
            menu.dispose();
        }
        menu = new VentanaMenu(this::iniciarLeccion, this::iniciarEvaluacion, () -> System.exit(0));
        menu.setVisible(true);
    }

}
