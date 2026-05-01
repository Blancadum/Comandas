import java.util.ArrayList;
import java.time.LocalDateTime;

/**
 * PASO 2: Clase Pedido
 *
 * Representa un pedido de un cliente
 */
public class Pedido {

    // PASO 2.1: Atributos
    // TODO: private int id;
    // TODO: private ArrayList<Plato> items;
    // TODO: private ArrayList<Integer> cantidades;
    // TODO: private String estado;  // "pendiente", "en_prep", "listo"
    // TODO: private LocalDateTime fecha;

    // PASO 2.2: Constructor
    // PISTA: recibe id, inicializa ArrayList, estado="pendiente", fecha actual
    // TODO: public Pedido(int id) {
    // TODO:     this.id = id;
    // TODO:     items = new ArrayList<>();
    // TODO:     cantidades = new ArrayList<>();
    // TODO:     estado = "pendiente";
    // TODO:     fecha = LocalDateTime.now();
    // TODO: }

    // PASO 2.3: agregarItem
    // TODO: public void agregarItem(Plato p, int cantidad) throws IllegalArgumentException {
    // TODO:     if (cantidad <= 0) {
    // TODO:         throw new IllegalArgumentException("Cantidad debe ser > 0");
    // TODO:     }
    // TODO:     items.add(p);
    // TODO:     cantidades.add(cantidad);
    // TODO:     System.out.println("✅ Agregado al pedido");
    // TODO: }

    // PASO 2.4: verPedido
    // TODO: public void verPedido() {
    // TODO:     if (estaVacio()) {
    // TODO:         System.out.println("📭 Pedido vacío");
    // TODO:         return;
    // TODO:     }
    // TODO:     System.out.println("=== PEDIDO #" + id + " ===");
    // TODO:     for (int i = 0; i < items.size(); i++) {
    // TODO:         Plato p = items.get(i);
    // TODO:         int cant = cantidades.get(i);
    // TODO:         System.out.println("[" + i + "] " + cant + "x " + p.getNombre() + " (" + p.getPrecio() + "€)");
    // TODO:     }
    // TODO: }

    // PASO 2.5: calcularSubtotal
    // TODO: public double calcularSubtotal() {
    // TODO:     double subtotal = 0;
    // TODO:     for (int i = 0; i < items.size(); i++) {
    // TODO:         Plato p = items.get(i);
    // TODO:         int cant = cantidades.get(i);
    // TODO:         subtotal += p.getPrecio() * cant;
    // TODO:     }
    // TODO:     return subtotal;
    // TODO: }

    // PASO 2.6: cambiarEstado
    // TODO: public void cambiarEstado(String nuevoEstado) {
    // TODO:     if (nuevoEstado.equals("pendiente") || nuevoEstado.equals("en_prep") || nuevoEstado.equals("listo")) {
    // TODO:         estado = nuevoEstado;
    // TODO:         System.out.println("✅ Estado: " + estado);
    // TODO:     } else {
    // TODO:         System.out.println("❌ Estado inválido");
    // TODO:     }
    // TODO: }

    // PASO 2.7: eliminarItem
    // TODO: public void eliminarItem(int index) {
    // TODO:     if (index >= 0 && index < items.size()) {
    // TODO:         items.remove(index);
    // TODO:         cantidades.remove(index);
    // TODO:         System.out.println("✅ Eliminado");
    // TODO:     } else {
    // TODO:         System.out.println("❌ Índice inválido");
    // TODO:     }
    // TODO: }

    // PASO 2.8: estaVacio
    // TODO: public boolean estaVacio() {
    // TODO:     return items.size() == 0;
    // TODO: }

    // PASO 2.9: Getters
    // TODO: public int getId() { return id; }
    // TODO: public String getEstado() { return estado; }
    // TODO: public ArrayList<Plato> getItems() { return items; }
    // TODO: public ArrayList<Integer> getCantidades() { return cantidades; }
}
