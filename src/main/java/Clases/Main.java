package Clases;

import Interfaz.LogIn;
import java.awt.Color;
import java.awt.Font;
import javax.swing.UIManager;
import javax.swing.JOptionPane;
/**
 *
 * @author elean
 */
public class Main {
    public static void main(String[] args) {
        LogIn log=new LogIn();
        log.setVisible(true);
        UIManager UI;
        UI = null;
        UI.put("OptionPane.background", new Color(19,64,116));
        UI.put("Panel.background", new Color(19,64,116));
        UI.put("OptionPane.messageForeground", new Color(238,244,237));
        UI.put("Button.foreground", new Color(19,64,116));
        UI.put("Button.background", new Color(238,244,237));
        UI.put("OptionPane.messageFont", new Font("Tahoma", Font.BOLD, 14));
        UI.put("OptionPane.buttonFont", new Font("Tahoma", Font.BOLD, 12));
    }
}
