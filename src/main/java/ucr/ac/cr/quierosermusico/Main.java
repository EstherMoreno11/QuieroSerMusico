/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package ucr.ac.cr.quierosermusico;

import ucr.ac.cr.quierosermusico.controller.ControladorPrincipal;
import javax.swing.SwingUtilities;
/**
 *
 * @author Usuario
 */


public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ControladorPrincipal().mostrarInicio());
    }
}
