package data;

import model.*;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

import data.*;

    public class GestorDatos {
        public List<Direccion> cargaTxTDireccion(String resourceName) {

            List<Direccion> direccionsList = new ArrayList<>(); //Inicializar la lista

            ClassLoader classLoader = getClass().getClassLoader();

            try {
                InputStream archivo = classLoader.getResourceAsStream(resourceName);
                if (archivo == null) {
                    System.err.println("No se encuentra el archivo " + resourceName);
                    return direccionsList;
                }

                try {
                    BufferedReader br = new BufferedReader(new InputStreamReader(archivo));

                    String linea; //Variable donde se va a almacenar la linea
                    int nroLinea = 0; //Numero de linea que se va a revisar

                    while ((linea = br.readLine()) != null) {
                        nroLinea++; //Para sumar la linea

                        if (linea.trim().isEmpty()) continue;

                        //Separamos el archivo por ;
                        String[] split = linea.split(";");


                        //System.err.println("Linea " + nroLinea + ": " + split.length);

                        String calle = split[0].trim();
                        String numeroStr = split[1].trim();
                        String ciudad = split[2].trim();
                        String region = split[3].trim();
                        String pais = split[4].trim();

                        int numero = Integer.parseInt(numeroStr); //Para transformar de String a Double las toneladas

                        Direccion direcciones = new Direccion(calle, numero, ciudad, region, pais);
                        direccionsList.add(direcciones);

                    }
                } catch (NullPointerException exception) {
                    System.err.println("Null Pointer Exception");
                }
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
            return direccionsList;
        }

        public List<CentroCultivo> cargaTxTCentroCultivo(String resourceName) {

            List<CentroCultivo> centroCultivos = new ArrayList<>(); //Inicializar la lista

            ClassLoader classLoader = getClass().getClassLoader();

            try {
                InputStream archivo = classLoader.getResourceAsStream(resourceName);
                if (archivo == null) {
                    System.err.println("No se encuentra el archivo " + resourceName);
                    return centroCultivos;
                }

                try {
                    BufferedReader br = new BufferedReader(new InputStreamReader(archivo));

                    String linea; //Variable donde se va a almacenar la linea
                    int nroLinea = 0; //Numero de linea que se va a revisar

                    while ((linea = br.readLine()) != null) {
                        nroLinea++; //Para sumar la linea

                        if (linea.trim().isEmpty()) continue;

                        //Separamos el archivo por ;
                        String[] split = linea.split(";");


                        //System.err.println("Linea " + nroLinea + ": " + split.length);

                        String nombre = split[0].trim();
                        String comuna = split[1].trim();
                        String toneladasStr = split[2].trim();

                        double toneladas = Double.parseDouble(toneladasStr); //Para transformar de String a Double las toneladas


                        CentroCultivo productos = new CentroCultivo(nombre, comuna, toneladas);
                        centroCultivos.add(productos);

                    }
                } catch (NullPointerException exception) {
                    System.err.println("D");
                }
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
            return centroCultivos;
        }


        public List<PlantaProceso> cargaTxTPlantaProceso(String resourceName) {

            List<PlantaProceso> plantaProceso = new ArrayList<>(); //Inicializar la lista

            ClassLoader classLoader = getClass().getClassLoader();

            try {
                InputStream archivo = classLoader.getResourceAsStream(resourceName);
                if (archivo == null) {
                    System.err.println("No se encuentra el archivo " + resourceName);
                    return plantaProceso;
                }

                try {
                    BufferedReader br = new BufferedReader(new InputStreamReader(archivo));

                    String linea; //Variable donde se va a almacenar la linea
                    int nroLinea = 0; //Numero de linea que se va a revisar

                    while ((linea = br.readLine()) != null) {
                        nroLinea++; //Para sumar la linea

                        if (linea.trim().isEmpty()) continue;

                        //Separamos el archivo por ;
                        String[] split = linea.split(";");


                        //System.err.println("Linea " + nroLinea + ": " + split.length);

                        String nombre = split[0].trim();
                        String comuna = split[1].trim();
                        String capacidad = split[2].trim();

                        double capacidadDouble = Double.parseDouble(capacidad); //Para transformar de String a Double las toneladas


                        PlantaProceso procesos = new PlantaProceso(nombre, comuna, capacidadDouble);
                        plantaProceso.add(procesos);

                    }
                } catch (NullPointerException exception) {
                    System.err.println("D");
                }
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
            return plantaProceso;
        }

        public static void cargaPolimorfismo() {
            List<UnidadOperativa> unidadesOperativas = new ArrayList<>();

            //Llenado manual de los elementos dentro de la lista de UnidadOperativa

            unidadesOperativas.add(new CentroCultivo("Cultivo1", "Puerto Montt", 25000));
            unidadesOperativas.add(new CentroCultivo("Cultivo2", "Puerto Montt", 35000));
            unidadesOperativas.add(new PlantaProceso("Planta1", "Puerto Varas", 30000));
            unidadesOperativas.add(new PlantaProceso("Planta2", "Puenta Arenas", 18500));
            unidadesOperativas.add(new PlantaProceso("Planta3", "Puerto Montt", 27890));

            for (UnidadOperativa unidadOperativa: unidadesOperativas) {
                if (unidadOperativa instanceof CentroCultivo) {
                    CentroCultivo centroCultivo = (CentroCultivo) unidadOperativa;
                    System.out.println("Centro de Cultivo");
                    unidadOperativa.mostrarInformacion();
                }

                if (unidadOperativa instanceof PlantaProceso){
                    PlantaProceso plantaProceso = (PlantaProceso) unidadOperativa;
                    System.out.println("Planta de Proceso");
                    unidadOperativa.mostrarInformacion();
                }
            }
        }

        public static void gestorEntidades() {
            ArrayList<Registrable> entidadesInterfaz = new ArrayList<>();

            entidadesInterfaz.add(new CentroCultivo("MaxiCultivo","Puerto Varas", 25000));
            entidadesInterfaz.add(new CentroCultivo("MegaCultivo","Puerto Montt", 15000));
            entidadesInterfaz.add(new PlantaProceso("MaxiPlanta","Puerto Varas", 50000));
            entidadesInterfaz.add(new PlantaProceso("MegaPlanta","Puerto Varas", 26000));
            entidadesInterfaz.add(new Sueldo(650000, "Fonasa", 0.07, (int) (650000 * (1 - 0.07))));
            entidadesInterfaz.add(new Sueldo(890000, "Isapre", 0.1, (int) (650000 * ( 1 - 0.1))));
            entidadesInterfaz.add(new Direccion("Pajaritos", 2235, "Puerto Montt", "De Los Lagos", "Chile"));

                for (Registrable registrable: entidadesInterfaz) {
                    if (registrable instanceof CentroCultivo) {
                        System.out.println("Centro de cultivo");
                        registrable.mostrarResumen();
                    }

                    if (registrable instanceof PlantaProceso) {
                        System.out.println("Planta de Proceso");
                        registrable.mostrarResumen();
                    }

                    if (registrable instanceof Sueldo) {
                        System.out.println("Sueldo de prueba");
                        registrable.mostrarResumen();
                    }

                    if (registrable instanceof Direccion) {
                        System.out.println("Dirección");
                        registrable.mostrarResumen();
                    }

            }


        }
}
