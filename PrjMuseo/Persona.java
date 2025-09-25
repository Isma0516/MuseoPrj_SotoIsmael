/**
 * Esta clase representa a una persona que este relacionada con el museo.
 * Cada persona queda determinada por un nombre, identificación y otro objeto BoletoMuseo
 * @version 1, 21/9/2025
 * @author Ismael Soto
 */
public class Persona {
    private String nombre;  /** nombre de la persona */
    private String identificacion;  /** identificación de la persona */
    private BoletoMuseo miBoleto;   /** boleto del museo asignado a la persona */
    
    /**
     * Crea una persona a partir de sus datos 
     * @param nombre Nombre de la persona que visita el museo
     * @param ident Identificación de la persona que visita el museo
     */
    public Persona(String nombre, String ident) {
        this(nombre);
        identificacion = ident;
    }
    
    /**
     * Crea una persona a partir de su nombre
     * @param nombre Nombre de la persona que visita el museo
     */
    public Persona(String nombre) {
        this.nombre = nombre;
    }
    
    /**
     * Cambiar o ingresar la identificación de la persona
     * @param pIdentificacion identificacion de la persona
     */
    public void setIdentificacion(String pIdentificacion) {
        identificacion = pIdentificacion;
    }
    
    /**
     * Asignar un boleto asociado a la persona
     * @param pMiBoleto Boleto que se asociara a la persona
     */
    public void asignarBoleto(BoletoMuseo pMiBoleto) {
        miBoleto = pMiBoleto;
    }
    
    /**
     * Consulta del boleto asociado a la persona
     * @return número de boleto asociado a la persona
     */
    public int consultarMiNumeroDeBoleto() {
        return miBoleto.getNumeroBoleto();
    }
    
    /**
     * Consulta de los datos relacionados a la persona
     * @return nombre, identificación y boletos asignados a la persona
     */
    public String toString() {
        String msg = "Persona\n";
        msg += " Nombre: " + nombre + "\n";
        msg += " Identificacion: " + identificacion + "\n";
        if (miBoleto != null) {
        msg += " Boleto asignado: #" + miBoleto.getNumeroBoleto() + "\n";
        } else {
        msg += " Boleto asignado: (ninguno)\n";
        }
        return msg;
    }
}