package ui;
import javax.swing.JOptionPane;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

import model.*;

public class ui {
    public static void uiMain() {
        int menuOptionInt = 0;

        double toneladasOptionDouble = 0;
        double capacidadOptionDouble = 0;
        String input;
        Scanner scanner = new Scanner(System.in);

        ArrayList<Registrable> uiFunctionality = new ArrayList<>();


        String menuOption = JOptionPane.showInputDialog("""
                Ingrese el número que desea elegir: 
                1. Revisar bucle de interfaz
                2. Salir
                """);

        do {
            try {
                menuOptionInt = Integer.parseInt(menuOption); //Transformar la opción del usuario a número
            } catch (InputMismatchException e) {
                JOptionPane.showMessageDialog(null, "Por favor ingrese un número valido");
                menuOption = JOptionPane.showInputDialog("""
                        Ingrese el número que desea elegir: 
                        1. Revisar bucle de interfaz
                        2. Salir
                        """);

                menuOptionInt = Integer.parseInt(menuOption);

            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Por favor ingrese un número valido");
                menuOption = JOptionPane.showInputDialog("""
                        Ingrese el número que desea elegir: 
                        1. Revisar bucle de interfaz
                        2. Salir
                        """);
            }

            try {
                switch (menuOptionInt) {
                    case 1:
                        JOptionPane.showMessageDialog(null, "Para este ejemplo, usaremos solamente el ingreso a las entidades Centro de Cultivo y Planta de Proceso");
                        JOptionPane.showMessageDialog(null, "Primero, ingrese los datos del Centro de Cultivo");

                        String centroNombre = JOptionPane.showInputDialog(null, "Nombre");
                        String centroComuna = JOptionPane.showInputDialog(null, "Comuna");
                        double centroToneladas = Double.parseDouble(JOptionPane.showInputDialog(null, "Toneladas por centro"));

                        uiFunctionality.add(new CentroCultivo(centroNombre, centroComuna, centroToneladas));

                        JOptionPane.showMessageDialog(null, "Ahora, los datos de la planta de proceso");

                        String plantaNombre = JOptionPane.showInputDialog(null, "Nombre");
                        String plantaComuna = JOptionPane.showInputDialog(null, "Comuna");
                        double plantaCapacidad = Double.parseDouble(JOptionPane.showInputDialog(null, "Capacidad de la planta"));

                        uiFunctionality.add(new PlantaProceso(plantaNombre, plantaComuna, plantaCapacidad));

                        for (Registrable registrable : uiFunctionality) {
                            if (registrable instanceof PlantaProceso) {
                                System.out.println("Planta de Proceso");
                                registrable.mostrarResumen();

                            }

                            if (registrable instanceof CentroCultivo) {
                                System.out.println("Planta de Proceso");
                                registrable.mostrarResumen();
                            }
                        }
                        menuOption = "2";
                        break;
                    case 2:
                        JOptionPane.showMessageDialog(null, "Muchas gracias por probar la funcionalidad!");
                        break;
                    default:
                        throw new IllegalStateException("Unexpected value: " + menuOptionInt);
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null ,"Por favor elija valores permitidos");
                break;
            }

        } while (menuOptionInt != 2);



    }
}
