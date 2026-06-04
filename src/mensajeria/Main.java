package mensajeria;

import mensajeria.modelo.PaqueteEnvio;
import mensajeria.servicio.GestorPaqueteEnvio;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);
    private static final GestorPaqueteEnvio gestor = new GestorPaqueteEnvio();

    public static void main(String[] args) {
        int opcion;

        do {
            mostrarMenu();
            opcion = leerEntero("Seleccione una opcion: ");

            try {
                ejecutarOpcion(opcion);
            } catch (IllegalArgumentException | IllegalStateException e) {
                System.out.println("Error: " + e.getMessage());
            }

            if (opcion != 15) {
                pausar();
            }

        } while (opcion != 15);

        scanner.close();
    }

    private static void mostrarMenu() {
        System.out.println();
        System.out.println("Sistema de mensajeria - Paquetes de envio");
        System.out.println("1. Registrar paquete");
        System.out.println("2. Ver todos los paquetes registrados");
        System.out.println("3. Ver paquetes pendientes");
        System.out.println("4. Procesar siguiente paquete");
        System.out.println("5. Ver historial de paquetes procesados");
        System.out.println("6. Buscar paquete por numero de guia usando Map");
        System.out.println("7. Buscar paquete por destinatario usando Stream");
        System.out.println("8. Filtrar paquetes usando Stream");
        System.out.println("9. Ordenar paquetes usando Stream");
        System.out.println("10. Ver estadisticas usando Stream y Map");
        System.out.println("11. Ver agrupamientos usando Stream y Map");
        System.out.println("12. Cancelar paquete pendiente");
        System.out.println("13. Deshacer ultimo procesamiento");
        System.out.println("14. Ver cantidad de paquetes");
        System.out.println("15. Salir");
    }

    private static void ejecutarOpcion(int opcion) {
        switch (opcion) {
            case 1 -> registrarPaquete();
            case 2 -> gestor.verTodosLosPaquetes();
            case 3 -> gestor.verPaquetesPendientes();
            case 4 -> gestor.procesarSiguientePaquete();
            case 5 -> gestor.verHistorialProcesados();
            case 6 -> buscarPorNumeroGuia();
            case 7 -> buscarPorDestinatario();
            case 8 -> filtrarPaquetes();
            case 9 -> ordenarPaquetes();
            case 10 -> gestor.mostrarEstadisticas();
            case 11 -> gestor.mostrarAgrupamientos();
            case 12 -> cancelarPaquetePendiente();
            case 13 -> gestor.deshacerUltimoProcesamiento();
            case 14 -> gestor.verCantidades();
            case 15 -> System.out.println("Saliendo del sistema...");
            default -> System.out.println("Opcion no valida. Intente nuevamente.");
        }
    }

    private static void registrarPaquete() {
        System.out.println();
        System.out.println("Registrar paquete");

        String numeroGuia = leerTexto("Numero de guia: ");
        String remitente = leerTexto("Remitente: ");
        String destinatario = leerTexto("Destinatario: ");
        String ciudadDestino = leerTexto("Ciudad destino: ");
        String tipoPaquete = leerTexto("Tipo de paquete: ");
        double pesoKg = leerDouble("Peso en kg: ");

        PaqueteEnvio paquete = new PaqueteEnvio(
                numeroGuia,
                remitente,
                destinatario,
                ciudadDestino,
                tipoPaquete,
                pesoKg
        );

        gestor.registrarPaquete(paquete);
    }

    private static void buscarPorNumeroGuia() {
        System.out.println();
        System.out.println("Buscar paquete por numero de guia usando Map");

        String numeroGuia = leerTexto("Ingrese el numero de guia: ");
        PaqueteEnvio encontrado = gestor.buscarPorNumeroGuia(numeroGuia);

        System.out.println("Paquete encontrado:");
        System.out.println(encontrado);
    }

    private static void buscarPorDestinatario() {
        System.out.println();
        System.out.println("Buscar paquete por destinatario usando Stream");

        String destinatario = leerTexto("Ingrese el nombre del destinatario: ");
        Optional<PaqueteEnvio> encontrado = gestor.buscarPorDestinatarioStream(destinatario);

        if (encontrado.isPresent()) {
            System.out.println("Paquete encontrado:");
            System.out.println(encontrado.get());
        } else {
            System.out.println("No se encontro un paquete con ese destinatario.");
        }
    }

    private static void filtrarPaquetes() {
        System.out.println();
        System.out.println("Filtrar paquetes usando Stream");
        System.out.println("1. Filtrar por estado");
        System.out.println("2. Filtrar por ciudad destino");
        System.out.println("3. Filtrar por tipo de paquete");

        int opcion = leerEntero("Seleccione el filtro: ");
        List<PaqueteEnvio> resultado;

        switch (opcion) {
            case 1 -> {
                String estado = leerTexto("Ingrese estado (PENDIENTE, PROCESADO o CANCELADO): ");
                resultado = gestor.filtrarPorEstado(estado);
                mostrarLista(resultado);
            }
            case 2 -> {
                String ciudad = leerTexto("Ingrese ciudad destino: ");
                resultado = gestor.filtrarPorCiudadDestino(ciudad);
                mostrarLista(resultado);
            }
            case 3 -> {
                String tipo = leerTexto("Ingrese tipo de paquete: ");
                resultado = gestor.filtrarPorTipoPaquete(tipo);
                mostrarLista(resultado);
            }
            default -> System.out.println("Opcion de filtro no valida.");
        }
    }

    private static void ordenarPaquetes() {
        System.out.println();
        System.out.println("Ordenar paquetes usando Stream");
        System.out.println("1. Ordenar por ciudad destino");
        System.out.println("2. Ordenar por peso");
        System.out.println("3. Ordenar por numero de guia descendente");

        int opcion = leerEntero("Seleccione el ordenamiento: ");
        List<PaqueteEnvio> resultado;

        switch (opcion) {
            case 1 -> {
                resultado = gestor.ordenarPorCiudadDestino();
                mostrarLista(resultado);
            }
            case 2 -> {
                resultado = gestor.ordenarPorPeso();
                mostrarLista(resultado);
            }
            case 3 -> {
                resultado = gestor.ordenarPorNumeroGuiaDescendente();
                mostrarLista(resultado);
            }
            default -> System.out.println("Opcion de ordenamiento no valida.");
        }
    }

    private static void cancelarPaquetePendiente() {
        System.out.println();
        System.out.println("Cancelar paquete pendiente");

        String numeroGuia = leerTexto("Ingrese el numero de guia del paquete a cancelar: ");
        gestor.cancelarPaquetePendiente(numeroGuia);
    }

    private static void mostrarLista(List<PaqueteEnvio> paquetes) {
        if (paquetes.isEmpty()) {
            System.out.println("No se encontraron paquetes.");
            return;
        }

        paquetes.forEach(System.out::println);
    }

    private static String leerTexto(String mensaje) {
        String texto;

        do {
            System.out.print(mensaje);
            texto = scanner.nextLine().trim();

            if (texto.isBlank()) {
                System.out.println("El campo no puede estar vacio.");
            }

        } while (texto.isBlank());

        return texto;
    }

    private static int leerEntero(String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Debe ingresar un numero entero valido.");
            }
        }
    }

    private static double leerDouble(String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                double valor = Double.parseDouble(scanner.nextLine().trim());

                if (valor <= 0) {
                    System.out.println("El valor debe ser mayor que cero.");
                    continue;
                }

                return valor;
            } catch (NumberFormatException e) {
                System.out.println("Debe ingresar un numero decimal valido.");
            }
        }
    }

    private static void pausar() {
        System.out.println();
        System.out.println("Presione ENTER para continuar...");
        scanner.nextLine();
    }
}