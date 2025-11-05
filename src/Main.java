import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class Main {

    private final List<Cliente> clientes = new ArrayList<>();
    private List<Administrador> administradores = new ArrayList<>();

    public void agregarCliente(String id, String nombre, BigDecimal monto) throws ClienteProhibidoException {
        if (nombre.equalsIgnoreCase("Brayan") || nombre.equalsIgnoreCase("Bryan")) {
            throw new ClienteProhibidoException("No se puede vender a " + nombre);
        }
        clientes.add(new Cliente(id, nombre, monto));
        System.out.println("Cliente agregado correctamente.");
    }

    public void agregarAdministrador(String id, String nombre) throws AdministradorProhibidoException {
        List<String> prohibidos = Arrays.asList("Daniela", "Valeria", "Valentina", "Isaac");
        if (prohibidos.stream().anyMatch(n -> n.equalsIgnoreCase(nombre))) {
            throw new AdministradorProhibidoException(nombre + " no puede ser administrador.");
        }
        administradores.add(new Administrador(id, nombre));
        System.out.println("Administrador agregado correctamente.");
    }

    public Cliente clienteConMayorCompra() {
        if (clientes.isEmpty()) return null;
        Cliente mayor = clientes.getFirst();
        for (Cliente c : clientes) {
            if (c.getMontoCompra().compareTo(mayor.getMontoCompra()) > 0) {
                mayor = c;
            }
        }
        return mayor;
    }

    public BigDecimal promedioCompras() {
        if (clientes.isEmpty()) return BigDecimal.ZERO;
        BigDecimal suma = BigDecimal.ZERO;
        for (Cliente c : clientes) {
            suma = suma.add(c.getMontoCompra());
        }
        return suma.divide(BigDecimal.valueOf(clientes.size()), 2, BigDecimal.ROUND_HALF_UP);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Main sistema = new Main();
        int opcion;

        do {
            System.out.println("--- MENÚ ---");
            System.out.println("1. Agregar cliente");
            System.out.println("2. Agregar administrador");
            System.out.println("3. Cliente con mayor compra");
            System.out.println("4. Promedio de compras");
            System.out.println("5. Salir");
            System.out.print("Opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            try {
                switch (opcion) {
                    case 1:
                        System.out.print("ID del cliente: ");
                        String idC = sc.nextLine();
                        System.out.print("Nombre del cliente: ");
                        String nombreC = sc.nextLine();
                        System.out.print("Monto de compra: ");
                        BigDecimal monto = new BigDecimal(sc.nextLine());
                        sistema.agregarCliente(idC, nombreC, monto);
                        break;

                    case 2:
                        System.out.print("ID del administrador: ");
                        String idA = sc.nextLine();
                        System.out.print("Nombre del administrador: ");
                        String nombreA = sc.nextLine();
                        sistema.agregarAdministrador(idA, nombreA);
                        break;

                    case 3:
                        Cliente mayor = sistema.clienteConMayorCompra();
                        if (mayor != null)
                            System.out.println("Cliente con mayor compra: " + mayor.getNombre() + " - $" + mayor.getMontoCompra());
                        else
                            System.out.println("No hay clientes registrados.");
                        break;

                    case 4:
                        System.out.println("Promedio de compras: $" + sistema.promedioCompras());
                        break;

                    case 5:
                        System.out.println("Fin del programa.");
                        break;

                    default:
                        System.out.println("Opción no válida.");
                }
            } catch (ClienteProhibidoException | AdministradorProhibidoException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Error inesperado: " + e.getMessage());
            }

        } while (opcion != 5);

        sc.close();
    }
}