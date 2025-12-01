public class Envio {
    
    private String Codigo; 
    private String destinatario; 
    private double costoBase; 

    public Envio(String Codigo,String destinatario,double costoBase ){

        this.Codigo= Codigo; 
        this.destinatario = destinatario; 
        this.costoBase = costoBase; 


    }
    public String getDestinatario() {
        return destinatario;
    }
    public void setDestinatario(String destinatario) {
        this.destinatario = destinatario;
    }
    public double getCostoBase() {
        return costoBase;
    }
    public void setCostoBase(double costoBase) {
        this.costoBase = costoBase;
    }
    public String getCodigo() {
        return Codigo;
    }
    
   

    public String obtenerDetalles() {
        return "Código: " + Codigo +
               "  Destinatario: " + destinatario +
               " Costo Base: " + costoBase;


}
}