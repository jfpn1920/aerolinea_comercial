import java.util.Scanner;
public class aerolinea_comercial {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        String[] vuelos = new String[10];
        String[] aerolineas = new String[10];
        String[] origenes = new String[10];
        String[] destinos = new String[10];
        String[] fechas = new String[10];
        String[] horasSalida = new String[10];
        String[] horasLlegada = new String[10];
        int[] capacidades = new int[10];
        String[] estados = new String[10];
        int total = 0;
        int opcion;
        //-------------------------------------------//
        //--|menu_principal_de_aerolinea_comercial|--//
        //-------------------------------------------//
        do {
            System.out.println("menu principal de aerolinea comercial");
            System.out.println("1) Registrar vuelo");
            System.out.println("2) Editar vuelo");
            System.out.println("3) Listar vuelos");
            System.out.println("4) Buscar vuelo");
            System.out.println("5) Eliminar vuelo");
            System.out.println("6) Mostrar resumen");
            System.out.println("7) Salir");
            System.out.print("Seleccione una opcion: ");
            opcion = entrada.nextInt();
            entrada.nextLine();
            switch (opcion) {
                //---------------------//
                //--|registrar_vuelo|--//
                //---------------------//
                case 1:
                    if (total >= vuelos.length) {
                        System.out.println("No hay espacio para registrar mas vuelos.");
                        break;
                    }
                    int id = total + 1;
                    System.out.println("registro del vuelo");
                    System.out.println("id del vuelo a registrar: " + id);
                    System.out.print("numero de vuelo: ");
                    vuelos[total] = entrada.nextLine();
                    System.out.print("aerolinea: ");
                    aerolineas[total] = entrada.nextLine();
                    System.out.print("ciudad de origen: ");
                    origenes[total] = entrada.nextLine();
                    System.out.print("ciudad de destino: ");
                    destinos[total] = entrada.nextLine();
                    System.out.print("fecha del vuelo: ");
                    fechas[total] = entrada.nextLine();
                    System.out.print("hora de salida: ");
                    horasSalida[total] = entrada.nextLine();
                    System.out.print("hora de llegada: ");
                    horasLlegada[total] = entrada.nextLine();
                    System.out.print("capacidad de pasajeros: ");
                    capacidades[total] = entrada.nextInt();
                    entrada.nextLine();
                    System.out.print("estado del vuelo: ");
                    estados[total] = entrada.nextLine();
                    System.out.println("Vuelo registrado correctamente.");
                    total++;
                    break;
                //------------------//
                //--|editar_vuelo|--//
                //------------------//
                case 2:
                    if (total == 0) {
                        System.out.println("No existen vuelos registrados.");
                        break;
                    }
                    System.out.println("Datos de los vuelos");
                    for (int i = 0; i < total; i++) {
                        System.out.println("ID: " + (i + 1) + " | Vuelo: " + vuelos[i] + " | Aerolinea: " + aerolineas[i] + " | Origen: " + origenes[i] + " | Destino: " + destinos[i] + " | Fecha: " + fechas[i] + " | Salida: " + horasSalida[i] + " | Llegada: " + horasLlegada[i] + " | Capacidad: " + capacidades[i] + " pasajeros | Estado: " + estados[i]);
                    }
                    System.out.print("Ingrese el ID del vuelo: ");
                    int idBuscar = entrada.nextInt();
                    entrada.nextLine();
                    if (idBuscar >= 1 && idBuscar <= total) {
                        int posicion = idBuscar - 1;
                        System.out.println("Editar el dato del vuelo");
                        System.out.print("Nuevo numero de vuelo: ");
                        vuelos[posicion] = entrada.nextLine();
                        System.out.print("Nueva aerolinea: ");
                        aerolineas[posicion] = entrada.nextLine();
                        System.out.print("Nueva ciudad de origen: ");
                        origenes[posicion] = entrada.nextLine();
                        System.out.print("Nueva ciudad de destino: ");
                        destinos[posicion] = entrada.nextLine();
                        System.out.print("Nueva fecha del vuelo: ");
                        fechas[posicion] = entrada.nextLine();
                        System.out.print("Nueva hora de salida: ");
                        horasSalida[posicion] = entrada.nextLine();
                        System.out.print("Nueva hora de llegada: ");
                        horasLlegada[posicion] = entrada.nextLine();
                        System.out.print("Nueva capacidad de pasajeros: ");
                        capacidades[posicion] = entrada.nextInt();
                        entrada.nextLine();
                        System.out.print("Nuevo estado del vuelo: ");
                        estados[posicion] = entrada.nextLine();
                        System.out.println("Vuelo actualizado correctamente.");
                    } else {
                        System.out.println("ID no encontrada.");
                    }
                    break;
                //-------------------//
                //--|listar_vuelos|--//
                //-------------------//
                case 3:
                    if (total == 0) {
                        System.out.println("No existen vuelos registrados.");
                    } else {
                        System.out.println("Lista de vuelos");
                        for (int i = 0; i < total; i++) {
                            System.out.println("ID: " + (i + 1) + " | Vuelo: " + vuelos[i] + " | Aerolinea: " + aerolineas[i] + " | Origen: " + origenes[i] + " | Destino: " + destinos[i] + " | Fecha: " + fechas[i] + " | Salida: " + horasSalida[i] + " | Llegada: " + horasLlegada[i] + " | Capacidad: " + capacidades[i] + " pasajeros | Estado: " + estados[i]);
                        }
                    }
                    break;
                //------------------//
                //--|buscar_vuelo|--//
                //------------------//
                case 4:
                    if (total == 0) {
                        System.out.println("No existen vuelos registrados.");
                        break;
                    }
                    System.out.println("busqueda de vuelo");
                    System.out.print("ingresa la id para buscar vuelo: ");
                    int idBusqueda = entrada.nextInt();
                    entrada.nextLine();
                    if (idBusqueda >= 1 && idBusqueda <= total) {
                        int posicion = idBusqueda - 1;
                        System.out.println("Datos del vuelo encontrado:");
                        System.out.println("ID: " + idBusqueda + " | Vuelo: " + vuelos[posicion] + " | Aerolinea: " + aerolineas[posicion] + " | Origen: " + origenes[posicion] + " | Destino: " + destinos[posicion] + " | Fecha: " + fechas[posicion] + " | Salida: " + horasSalida[posicion] + " | Llegada: " + horasLlegada[posicion] + " | Capacidad: " + capacidades[posicion] + " pasajeros | Estado: " + estados[posicion]);
                    } else {
                        System.out.println("ID no encontrada.");
                    }
                    break;
                //--------------------//
                //--|eliminar_vuelo|--//
                //--------------------//
                case 5:
                    if (total == 0) {
                        System.out.println("No existen vuelos registrados.");
                        break;
                    }
                    System.out.println("Datos de los vuelos");
                    for (int i = 0; i < total; i++) {
                        System.out.println("ID: " + (i + 1) + " | Vuelo: " + vuelos[i] + " | Aerolinea: " + aerolineas[i] + " | Origen: " + origenes[i] + " | Destino: " + destinos[i] + " | Fecha: " + fechas[i] + " | Salida: " + horasSalida[i] + " | Llegada: " + horasLlegada[i] + " | Capacidad: " + capacidades[i] + " pasajeros | Estado: " + estados[i]);
                    }
                    System.out.print("Ingrese el ID del vuelo a eliminar: ");
                    int idEliminar = entrada.nextInt();
                    entrada.nextLine();
                    if (idEliminar >= 1 && idEliminar <= total) {
                        int posicion = idEliminar - 1;
                        for (int i = posicion; i < total - 1; i++) {
                            vuelos[i] = vuelos[i + 1];
                            aerolineas[i] = aerolineas[i + 1];
                            origenes[i] = origenes[i + 1];
                            destinos[i] = destinos[i + 1];
                            fechas[i] = fechas[i + 1];
                            horasSalida[i] = horasSalida[i + 1];
                            horasLlegada[i] = horasLlegada[i + 1];
                            capacidades[i] = capacidades[i + 1];
                            estados[i] = estados[i + 1];
                        }
                        total--;
                        System.out.println("Vuelo eliminado correctamente.");
                    } else {
                        System.out.println("ID no encontrada.");
                    }
                    break;
                //---------------------//
                //--|mostrar_resumen|--//
                //---------------------//
                case 6:
                    if (total == 0) {
                        System.out.println("No existen vuelos registrados.");
                        break;
                    }
                    int programados = 0;
                    int enCurso = 0;
                    int finalizados = 0;
                    int cancelados = 0;
                    int pasajerosProgramados = 0;
                    for (int i = 0; i < total; i++) {
                        if (estados[i].equalsIgnoreCase("Programado")) {
                            programados++;
                        }
                        if (estados[i].equalsIgnoreCase("En curso")) {
                            enCurso++;
                        }
                        if (estados[i].equalsIgnoreCase("Finalizado")) {
                            finalizados++;
                        }
                        if (estados[i].equalsIgnoreCase("Cancelado")) {
                            cancelados++;
                        }
                        pasajerosProgramados += capacidades[i];
                    }
                    System.out.println("resumen de aerolinea");
                    System.out.println("Vuelos registrados: " + total);
                    System.out.println("Programados: " + programados);
                    System.out.println("En curso: " + enCurso);
                    System.out.println("Finalizados: " + finalizados);
                    System.out.println("Cancelados: " + cancelados);
                    System.out.println("Pasajeros programados: " + pasajerosProgramados);
                    break;
                //------------------------------//
                //--|salir_del_menu_principal|--//
                //------------------------------//
                case 7:
                    System.out.println("Gracias por utilizar Aerolinea Comercial.");
                    break;
                default:
                    System.out.println("Opcion no valida.");
            }
        } while (opcion != 7);
        entrada.close();
    }
}