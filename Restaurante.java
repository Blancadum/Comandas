import java.util.ArrayList;
import java.nio.file.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * PASO 3: Clase Restaurante
 *
 * Gestiona el menú, pedidos y ventas
 */
public class Restaurante {

    // PASO 3.1: Atributos
    // TODO: private ArrayList<Plato> menu;
    // TODO: private ArrayList<Pedido> pedidos;
    // TODO: private int contadorPedidos;

    // PASO 3.2: Constructor
    // TODO: public Restaurante() {
    // TODO:     menu = new ArrayList<>();
    // TODO:     pedidos = new ArrayList<>();
    // TODO:     contadorPedidos = 0;
    // TODO: }

    // PASO 3.3: cargarMenu()
    // PISTA: crea 8-10 platos con categorías: Entrantes, Platos, Bebidas, Postres
    // TODO: public void cargarMenu() {
    // TODO:     menu.add(new Plato(1, "Ensalada Mixta", "Entrantes", 8.50));
    // TODO:     menu.add(new Plato(2, "Tabla de Quesos", "Entrantes", 12.00));
    // TODO:     menu.add(new Plato(3, "Salmón a la Mantequilla", "Platos", 18.50));
    // TODO:     menu.add(new Plato(4, "Pasta Carbonara", "Platos", 14.00));
    // TODO:     menu.add(new Plato(5, "Filete de Res", "Platos", 22.00));
    // TODO:     menu.add(new Plato(6, "Agua 500ml", "Bebidas", 2.50));
    // TODO:     menu.add(new Plato(7, "Vino Tinto", "Bebidas", 15.00));
    // TODO:     menu.add(new Plato(8, "Tiramisú", "Postres", 7.50));
    // TODO:     menu.add(new Plato(9, "Mousse de Chocolate", "Postres", 8.00));
    // TODO:     System.out.println("✅ Menú cargado");
    // TODO: }

    // PASO 3.4: mostrarMenu()
    // TODO: public void mostrarMenu() {
    // TODO:     System.out.println("=== MENÚ COMPLETO ===");
    // TODO:     for (Plato p : menu) {
    // TODO:         System.out.println(p.getInfo());
    // TODO:     }
    // TODO: }

    // PASO 3.5: mostrarPorCategoria()
    // TODO: public void mostrarPorCategoria(String categoria) {
    // TODO:     System.out.println("=== " + categoria.toUpperCase() + " ===");
    // TODO:     for (Plato p : menu) {
    // TODO:         if (p.getCategoria().equalsIgnoreCase(categoria)) {
    // TODO:             System.out.println(p.getInfo());
    // TODO:         }
    // TODO:     }
    // TODO: }

    // PASO 3.6: buscarPlato()
    // TODO: public Plato buscarPlato(String nombre) {
    // TODO:     for (Plato p : menu) {
    // TODO:         if (p.getNombre().equalsIgnoreCase(nombre)) {
    // TODO:             return p;
    // TODO:         }
    // TODO:     }
    // TODO:     return null;
    // TODO: }

    // PASO 3.7: crearPedido()
    // TODO: public Pedido crearPedido() {
    // TODO:     contadorPedidos++;
    // TODO:     return new Pedido(contadorPedidos);
    // TODO: }

    // PASO 3.8: agregarAlPedido()
    // TODO: public void agregarAlPedido(Pedido pedidoActual, String nombre, int cantidad) throws IllegalArgumentException {
    // TODO:     Plato p = buscarPlato(nombre);
    // TODO:     if (p == null) {
    // TODO:         throw new IllegalArgumentException("Plato no encontrado");
    // TODO:     }
    // TODO:     pedidoActual.agregarItem(p, cantidad);
    // TODO: }

    // PASO 3.9: confirmarPedido()
    // TODO: public int confirmarPedido(Pedido pedido) throws IllegalArgumentException {
    // TODO:     if (pedido.estaVacio()) {
    // TODO:         throw new IllegalArgumentException("No puedes confirmar un pedido vacío");
    // TODO:     }
    // TODO:     pedidos.add(pedido);
    // TODO:     System.out.println("✅ Pedido #" + pedido.getId() + " confirmado");
    // TODO:     return pedido.getId();
    // TODO: }

    // PASO 3.10: mostrarPedidosPendientes()
    // TODO: public void mostrarPedidosPendientes() {
    // TODO:     System.out.println("=== PEDIDOS PENDIENTES ===");
    // TODO:     boolean hay = false;
    // TODO:     for (Pedido p : pedidos) {
    // TODO:         if (p.getEstado().equals("pendiente")) {
    // TODO:             System.out.println("Pedido #" + p.getId() + " - Estado: " + p.getEstado());
    // TODO:             hay = true;
    // TODO:         }
    // TODO:     }
    // TODO:     if (!hay) System.out.println("📭 No hay pedidos pendientes");
    // TODO: }

    // PASO 3.11: cambiarEstadoPedido()
    // TODO: public void cambiarEstadoPedido(int idPedido, String nuevoEstado) {
    // TODO:     for (Pedido p : pedidos) {
    // TODO:         if (p.getId() == idPedido) {
    // TODO:             p.cambiarEstado(nuevoEstado);
    // TODO:             return;
    // TODO:         }
    // TODO:     }
    // TODO:     System.out.println("❌ Pedido no encontrado");
    // TODO: }

    // PASO 3.12: generarCuenta()
    // TODO: public void generarCuenta(int idPedido, double porcentajePropina) {
    // TODO:     for (Pedido p : pedidos) {
    // TODO:         if (p.getId() == idPedido) {
    // TODO:             double subtotal = p.calcularSubtotal();
    // TODO:             double propina = subtotal * porcentajePropina / 100;
    // TODO:             double total = subtotal + propina;
    // TODO:
    // TODO:             System.out.println("\n========== CUENTA ==========");
    // TODO:             System.out.println("Pedido #" + idPedido);
    // TODO:             System.out.println("Subtotal: " + String.format("%.2f", subtotal) + "€");
    // TODO:             if (porcentajePropina > 0) {
    // TODO:                 System.out.println("Propina (" + porcentajePropina + "%): " + String.format("%.2f", propina) + "€");
    // TODO:             }
    // TODO:             System.out.println("TOTAL: " + String.format("%.2f", total) + "€");
    // TODO:             System.out.println("===========================\n");
    // TODO:
    // TODO:             guardarCuenta(idPedido, subtotal, propina, total);
    // TODO:             p.cambiarEstado("listo");
    // TODO:             return;
    // TODO:         }
    // TODO:     }
    // TODO:     System.out.println("❌ Pedido no encontrado");
    // TODO: }

    // PASO 3.13: guardarCuenta() (privado)
    // TODO: private void guardarCuenta(int idPedido, double subtotal, double propina, double total) {
    // TODO:     try {
    // TODO:         LocalDateTime ahora = LocalDateTime.now();
    // TODO:         String timestamp = ahora.format(DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss"));
    // TODO:         String nombre = "venta_" + timestamp + ".txt";
    // TODO:
    // TODO:         String contenido = "=== VENTA PEDIDO #" + idPedido + " ===\n" +
    // TODO:             "Subtotal: " + String.format("%.2f", subtotal) + "€\n" +
    // TODO:             "Propina: " + String.format("%.2f", propina) + "€\n" +
    // TODO:             "TOTAL: " + String.format("%.2f", total) + "€\n";
    // TODO:
    // TODO:         Path path = Paths.get(nombre);
    // TODO:         Files.write(path, contenido.getBytes(), StandardOpenOption.CREATE);
    // TODO:         System.out.println("✅ Cuenta guardada: " + nombre);
    // TODO:     } catch (Exception e) {
    // TODO:         System.out.println("❌ Error: " + e.getMessage());
    // TODO:     }
    // TODO: }
}
