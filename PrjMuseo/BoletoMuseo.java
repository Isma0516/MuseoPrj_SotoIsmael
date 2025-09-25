import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * Esta clase representa a un boleto para visitar el museo.
 * Cada boleto queda determinado por un precio, número de boleto y fecha de emisión
 * @version 1, 23/9/2025
 * @author Ismael Soto
 */
public class BoletoMuseo {
    private double precio;  /** precio del boleto */
    private int numeroBoleto;   /** número del boleto */
    private String fechaEmision;    /** fecha de emisión del boleto */
    private static int contador = 0;    /** contador utilizado para asignar los números de boleto */
    
    /**
     * Crea un boleto a partir del precio asignado, se le asigna la fecha de emisión y un número de boleto
     * @param precio Precio del boleto para visitar el museo
     */
    public BoletoMuseo(double precio) {
        this.precio = precio;
        contador++;
        this.numeroBoleto = contador;
        this.fechaEmision = establecerFechaEmisionBoleto();
    }
    
    /**
     * Retorna la fecha actual del sistema
     * @return fecha actual del sistema en formato yyyy-mm-dd
     */
    private String establecerFechaEmisionBoleto() {
        DateTimeFormatter f = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        return LocalDate.now().format(f);
    }
    
    /**
     * Consulta el número actual asignado al contador
     * @return número del contador
     */
    public static int getContador() {
        return contador;
    }
    
    /**
     * Consulta el número de boleto
     * @return número del boleto
     */
    public int getNumeroBoleto() {
        return numeroBoleto;
    }
    
    /**
     * Consulta el precio del boleto
     * @return precio del boleto
     */
    public double getPrecio() {
        return precio;
    }
    
    /**
     * Consulta de los datos relacionados al boleto
     * @return información del boleto
     */
    public String toString() {
        String msg = "BoletoMuseo\n";
        msg += " Numero: " + numeroBoleto + "\n";
        msg += " Precio: " + precio + "\n";
        msg += " Fecha Emision: " + fechaEmision;
        return msg;
    }
}