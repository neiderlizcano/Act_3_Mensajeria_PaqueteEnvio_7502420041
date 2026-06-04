package mensajeria.servicio;

import mensajeria.modelo.PaqueteEnvio;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Deque;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Optional;
import java.util.stream.Collectors;

public class GestorPaqueteEnvio {

    private final List<PaqueteEnvio> paquetes;
    private final Queue<PaqueteEnvio> pendientes;
    private final Deque<PaqueteEnvio> historial;
    private final Map<String, PaqueteEnvio> indicePorGuia;

    public GestorPaqueteEnvio() {
        this.paquetes = new ArrayList<>();
        this.pendientes = new LinkedList<>();
        this.historial = new ArrayDeque<>();
        this.indicePorGuia = new HashMap<>();
    }

    public void registrarPaquete(PaqueteEnvio paquete) {
        validarPaquete(paquete);

        if (indicePorGuia.containsKey(paquete.getNumeroGuia())) {
            throw new IllegalArgumentException("Ya existe un paquete con ese numero de guia.");
        }

        paquete.setEstado("PENDIENTE");

        paquetes.add(paquete);
        pendientes.offer(paquete);
        indicePorGuia.put(paquete.getNumeroGuia(), paquete);

        System.out.println("Paquete registrado correctamente.");
    }

    public void verTodosLosPaquetes() {
        if (paquetes.isEmpty()) {
            System.out.println("No hay paquetes registrados.");
            return;
        }

        System.out.println("\n--- TODOS LOS PAQUETES REGISTRADOS ---");
        paquetes.forEach(System.out::println);
    }

    public void verPaquetesPendientes() {
        if (pendientes.isEmpty()) {
            System.out.println("No hay paquetes pendientes.");
            return;
        }

        System.out.println("\n--- PAQUETES PENDIENTES ---");
        pendientes.forEach(System.out::println);

        System.out.println("Cantidad de pendientes: " + pendientes.size());
        System.out.println("Siguiente paquete a procesar: " + pendientes.peek());
    }

    public void procesarSiguientePaquete() {
        PaqueteEnvio procesado = pendientes.poll();

        if (procesado == null) {
            throw new IllegalStateException("No hay paquetes pendientes para procesar.");
        }

        procesado.setEstado("PROCESADO");
        historial.push(procesado);

        System.out.println("Paquete procesado correctamente:");
        System.out.println(procesado);
    }

    public void verHistorialProcesados() {
        if (historial.isEmpty()) {
            System.out.println("No hay paquetes procesados en el historial.");
            return;
        }

        System.out.println("\n--- HISTORIAL DE PAQUETES PROCESADOS ---");
        historial.forEach(System.out::println);

        System.out.println("Ultimo paquete procesado: " + historial.peek());
        System.out.println("Cantidad en historial: " + historial.size());
    }

    public PaqueteEnvio buscarPorNumeroGuia(String numeroGuia) {
        if (!indicePorGuia.containsKey(numeroGuia)) {
            throw new IllegalArgumentException("No existe un paquete con ese numero de guia.");
        }

        return indicePorGuia.get(numeroGuia);
    }

    public Optional<PaqueteEnvio> buscarPorDestinatarioStream(String destinatario) {
        return paquetes.stream()
                .filter(p -> p.getDestinatario().equalsIgnoreCase(destinatario))
                .findFirst();
    }

    public List<PaqueteEnvio> filtrarPorEstado(String estado) {
        return paquetes.stream()
                .filter(p -> p.getEstado().equalsIgnoreCase(estado))
                .toList();
    }

    public List<PaqueteEnvio> filtrarPorCiudadDestino(String ciudadDestino) {
        return paquetes.stream()
                .filter(p -> p.getCiudadDestino().equalsIgnoreCase(ciudadDestino))
                .toList();
    }

    public List<PaqueteEnvio> filtrarPorTipoPaquete(String tipoPaquete) {
        return paquetes.stream()
                .filter(p -> p.getTipoPaquete().equalsIgnoreCase(tipoPaquete))
                .toList();
    }

    public List<PaqueteEnvio> ordenarPorCiudadDestino() {
        return paquetes.stream()
                .sorted(Comparator.comparing(PaqueteEnvio::getCiudadDestino))
                .toList();
    }

    public List<PaqueteEnvio> ordenarPorPeso() {
        return paquetes.stream()
                .sorted(Comparator.comparingDouble(PaqueteEnvio::getPesoKg))
                .toList();
    }

    public List<PaqueteEnvio> ordenarPorNumeroGuiaDescendente() {
        return paquetes.stream()
                .sorted(Comparator.comparing(PaqueteEnvio::getNumeroGuia).reversed())
                .toList();
    }

    public Map<String, Long> obtenerCantidadPorEstado() {
        return paquetes.stream()
                .collect(Collectors.groupingBy(
                        PaqueteEnvio::getEstado,
                        Collectors.counting()
                ));
    }

    public Map<String, Long> obtenerCantidadPorCiudadDestino() {
        return paquetes.stream()
                .collect(Collectors.groupingBy(
                        PaqueteEnvio::getCiudadDestino,
                        Collectors.counting()
                ));
    }

    public Map<String, List<PaqueteEnvio>> agruparPorCiudadDestino() {
        return paquetes.stream()
                .collect(Collectors.groupingBy(PaqueteEnvio::getCiudadDestino));
    }

    public Map<String, List<PaqueteEnvio>> agruparPorTipoPaquete() {
        return paquetes.stream()
                .collect(Collectors.groupingBy(PaqueteEnvio::getTipoPaquete));
    }

    public List<String> obtenerDestinatarios() {
        return paquetes.stream()
                .map(PaqueteEnvio::getDestinatario)
                .toList();
    }

    public long contarPorEstado(String estado) {
        return paquetes.stream()
                .filter(p -> p.getEstado().equalsIgnoreCase(estado))
                .count();
    }

    public boolean existePaquetePendiente() {
        return paquetes.stream()
                .anyMatch(p -> p.getEstado().equalsIgnoreCase("PENDIENTE"));
    }

    public boolean todosTienenNumeroGuia() {
        return paquetes.stream()
                .allMatch(p -> p.getNumeroGuia() != null && !p.getNumeroGuia().isBlank());
    }

    public boolean noHayCancelados() {
        return paquetes.stream()
                .noneMatch(p -> p.getEstado().equalsIgnoreCase("CANCELADO"));
    }

    public Map<String, PaqueteEnvio> reconstruirIndiceConStream() {
        return paquetes.stream()
                .collect(Collectors.toMap(
                        PaqueteEnvio::getNumeroGuia,
                        p -> p,
                        (existente, repetido) -> existente
                ));
    }

    public void cancelarPaquetePendiente(String numeroGuia) {
        PaqueteEnvio paquete = indicePorGuia.get(numeroGuia);

        if (paquete == null) {
            throw new IllegalArgumentException("No existe un paquete con ese numero de guia.");
        }

        if (!paquete.getEstado().equalsIgnoreCase("PENDIENTE")) {
            throw new IllegalStateException("Solo se pueden cancelar paquetes pendientes.");
        }

        paquete.setEstado("CANCELADO");
        pendientes.removeIf(p -> p.getNumeroGuia().equalsIgnoreCase(numeroGuia));

        System.out.println("Paquete cancelado correctamente.");
    }

    public void deshacerUltimoProcesamiento() {
        if (historial.isEmpty()) {
            throw new IllegalStateException("No hay paquetes procesados para deshacer.");
        }

        PaqueteEnvio ultimo = historial.pop();
        ultimo.setEstado("PENDIENTE");
        pendientes.offer(ultimo);

        System.out.println("Se deshizo el ultimo procesamiento.");
        System.out.println("El paquete regreso a la cola de pendientes:");
        System.out.println(ultimo);
    }

    public void verCantidades() {
        System.out.println("\n--- CANTIDAD DE ELEMENTOS ---");
        System.out.println("Total registrados en List: " + paquetes.size());
        System.out.println("Total pendientes en Queue: " + pendientes.size());
        System.out.println("Total procesados en Deque: " + historial.size());
        System.out.println("Total indexados en Map: " + indicePorGuia.size());

        System.out.println("\n--- CONTEO POR ESTADO CON STREAM ---");
        obtenerCantidadPorEstado().forEach((estado, cantidad) ->
                System.out.println(estado + ": " + cantidad)
        );
    }

    public void mostrarEstadisticas() {
        System.out.println("\n--- ESTADISTICAS DEL SISTEMA ---");

        System.out.println("Total general: " + paquetes.size());
        System.out.println("Pendientes: " + contarPorEstado("PENDIENTE"));
        System.out.println("Procesados: " + contarPorEstado("PROCESADO"));
        System.out.println("Cancelados: " + contarPorEstado("CANCELADO"));

        System.out.println("\nCantidad por estado:");
        obtenerCantidadPorEstado().forEach((estado, cantidad) ->
                System.out.println(estado + ": " + cantidad)
        );

        System.out.println("\nCantidad por ciudad destino:");
        obtenerCantidadPorCiudadDestino().forEach((ciudad, cantidad) ->
                System.out.println(ciudad + ": " + cantidad)
        );

        System.out.println("\nValidaciones con Stream:");
        System.out.println("Existe paquete pendiente: " + existePaquetePendiente());
        System.out.println("Todos tienen numero de guia: " + todosTienenNumeroGuia());
        System.out.println("No hay paquetes cancelados: " + noHayCancelados());
    }

    public void mostrarAgrupamientos() {
        System.out.println("\n--- AGRUPAMIENTO POR CIUDAD DESTINO ---");
        agruparPorCiudadDestino().forEach((ciudad, lista) -> {
            System.out.println("Ciudad: " + ciudad);
            lista.forEach(System.out::println);
        });

        System.out.println("\n--- AGRUPAMIENTO POR TIPO DE PAQUETE ---");
        agruparPorTipoPaquete().forEach((tipo, lista) -> {
            System.out.println("Tipo: " + tipo);
            lista.forEach(System.out::println);
        });
    }

    private void validarPaquete(PaqueteEnvio paquete) {
        if (paquete == null) {
            throw new IllegalArgumentException("El paquete no puede ser nulo.");
        }

        if (paquete.getNumeroGuia() == null || paquete.getNumeroGuia().isBlank()) {
            throw new IllegalArgumentException("El numero de guia es obligatorio.");
        }

        if (paquete.getRemitente() == null || paquete.getRemitente().isBlank()) {
            throw new IllegalArgumentException("El remitente es obligatorio.");
        }

        if (paquete.getDestinatario() == null || paquete.getDestinatario().isBlank()) {
            throw new IllegalArgumentException("El destinatario es obligatorio.");
        }

        if (paquete.getCiudadDestino() == null || paquete.getCiudadDestino().isBlank()) {
            throw new IllegalArgumentException("La ciudad destino es obligatoria.");
        }

        if (paquete.getTipoPaquete() == null || paquete.getTipoPaquete().isBlank()) {
            throw new IllegalArgumentException("El tipo de paquete es obligatorio.");
        }

        if (paquete.getPesoKg() <= 0) {
            throw new IllegalArgumentException("El peso debe ser mayor que cero.");
        }
    }
}