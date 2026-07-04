import java.util.Scanner;

public class Operaciones {

    static final int MAX = 10;
    static String[] clientes = new String[MAX];
    static int[] horas = new int[MAX];
    static int[] servicios = new int[MAX];
    static int total = 0;

    public static void agendar(Scanner sc) {
        if (total == MAX) {
            System.out.println("La agenda esta llena. No se pueden agregar mas reservas hoy.");
            return;
        }

        String nombre = Validador.leerTexto(sc, "Nombre del cliente: ");
        if (!Validador.nombreValido(nombre)) {
            System.out.println("El nombre no puede estar vacio.");
            return;
        }

        int hora = Validador.leerEntero(sc, "Hora (8 a 17): ");
        if (!Validador.horaValida(hora)) {
            System.out.println("Hora invalida. Debe estar entre 8 y 17.");
            return;
        }

        if (horaOcupada(hora)) {
            System.out.println("Esa hora ya esta ocupada. Elige otra.");
            return;
        }

        System.out.println("Servicios disponibles: 1. Corte de cabello  2. Tinte  3. Manicure");
        int servicio = Validador.leerEntero(sc, "Codigo del servicio: ");
        if (!Validador.servicioValido(servicio)) {
            System.out.println("Servicio invalido. Debe ser 1, 2 o 3.");
            return;
        }

        clientes[total] = nombre;
        horas[total] = hora;
        servicios[total] = servicio;
        total++;
        System.out.println("Reserva agendada correctamente.");
    }

    public static void listar() {
        if (total == 0) {
            System.out.println("Aun no hay reservas.");
            return;
        }
        System.out.println("--- RESERVAS DEL DIA ---");
        for (int i = 0; i < total; i++) {
            System.out.println((i + 1) + ". " + clientes[i]
                    + " | hora: " + horas[i] + ":00"
                    + " | servicio: " + nombreServicio(servicios[i]));
        }
    }

    public static void cancelar(Scanner sc) {
        if (total == 0) {
            System.out.println("Aun no hay reservas.");
            return;
        }
        listar();
        int pos = Validador.leerEntero(sc, "Numero de reserva a cancelar: ");
        if (pos < 1 || pos > total) {
            System.out.println("Ese numero no existe en la agenda.");
            return;
        }

        int indice = pos - 1;
        for (int i = indice; i < total - 1; i++) {
            clientes[i] = clientes[i + 1];
            horas[i] = horas[i + 1];
            servicios[i] = servicios[i + 1];
        }
        total--;
        System.out.println("Reserva cancelada correctamente.");
    }

    public static void reporte() {
        if (total == 0) {
            System.out.println("Aun no hay reservas.");
            return;
        }
        double totalFacturado = 0;
        for (int i = 0; i < total; i++) {
            totalFacturado = totalFacturado + precioServicio(servicios[i]);
        }
        System.out.println("--- REPORTE DEL DIA ---");
        System.out.println("Total de citas: " + total);
        System.out.println("Total facturado: $" + totalFacturado);
    }

    private static boolean horaOcupada(int hora) {
        for (int i = 0; i < total; i++) {
            if (horas[i] == hora) {
                return true;
            }
        }
        return false;
    }

    private static String nombreServicio(int codigo) {
        switch (codigo) {
            case 1: return "Corte de cabello";
            case 2: return "Tinte";
            case 3: return "Manicure";
            default: return "Desconocido";
        }
    }

    private static double precioServicio(int codigo) {
        switch (codigo) {
            case 1: return 25000.0;
            case 2: return 60000.0;
            case 3: return 30000.0;
            default: return 0.0;
        }
    }
}