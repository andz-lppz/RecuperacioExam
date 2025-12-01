public class EnvioInternacional extends Envio {
    private double impuestoAduana; 

    public EnvioInternacional(String Codigo, String destinatario, double costoBase, double impuestoAduana){
        super(Codigo, destinatario, costoBase); 
        this.impuestoAduana = impuestoAduana; 
        
    }
    public double getImpuestoAduana() {
        return impuestoAduana;
    }
    public void setImpuestoAduana(double impuestoAduana) {
        this.impuestoAduana = impuestoAduana;
    }

    @Override
    public String obtenerDetalles() {
        // TODO Auto-generated method stub
        return super.obtenerDetalles()+ "-impuesto Aduana"+ impuestoAduana; 
    }

    

    }
    

