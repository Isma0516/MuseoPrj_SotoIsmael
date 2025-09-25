import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * Esta clase representa el total de ventas realizadas en el día.
 * Cada venta del día queda determinada por la fecha de la venta y una lista de los boletos vendidos
 * @version 1, 23/9/2025
 * @author Ismael Soto
 */
public class VentaDelDia {
    private String fechaDeLaVenta;  /** fecha de la venta realizada*/
    private List<BoletoMuseo> boletosVendidos;  /** lista de arreglo con los boletos vendidos la fecha de la venta */
    
    /**
     * Crea una venta del día a partir de la fecha del sistema y una lista de arreglo con los boletos asignados a la lista
     */
    public VentaDelDia() {
        fechaDeLaVenta = establecerFechaDeLaVenta();
        boletosVendidos = new ArrayList<>();
    }
    
    /**
     * Añade un boleto al arreglo de lista 
     * @param boleto Boleto de visita al museo
     */
    public void registrarVentaBoleto(BoletoMuseo boleto) {
        boletosVendidos.add(boleto);
    }
    
    /**
     * Calcula el total de boletos vendidos en el día
     * @return cantidad de boletos vendidos
     */
    public double calcularTotalVentaDelDia() {
        double total = 0.0;
        for (BoletoMuseo b : boletosVendidos) {
            total += b.getPrecio();
        }
        return total;
    }
    
    /**
     * Establece la fecha de la venta con la fecha del sistema
     * @return fecha actual del sistema
     */
    private String establecerFechaDeLaVenta() {
        DateTimeFormatter f = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        return LocalDate.now().format(f);
    }
    
    /**
     * Consulta de los datos relacionados a la venta del día
     * @return fecha de la venta, cantidad de boletos, total de la venta y la lista de arreglo con los boletos, cada uno con su numero y precio
     */
    public String toString() {
        String msg = "VentaDelDia\n";
        msg += " Fecha: " + fechaDeLaVenta + "\n";
        msg += " Cantidad de boletos: " + boletosVendidos.size() + "\n";
        msg += " Detalle:\n";
        for (BoletoMuseo b : boletosVendidos) {
            msg += " - Boleto #" + b.getNumeroBoleto() + " | " + b.getPrecio() + "\n";
        }
        msg += " Total: " + calcularTotalVentaDelDia();
        return msg;
    }
} 