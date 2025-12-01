public class EnvioLocal extends Envio {
    private int distanciaKm; 

    public EnvioLocal(String Codigo, String destinatario, double costoBase, int  distanciaKm){
        super(Codigo, destinatario, costoBase); 
        this.distanciaKm = distanciaKm; 
    }
    public int getDistanciaKm() {
        return distanciaKm;
    }
    public void setDistanciaKm(int distanciaKm) {
        this.distanciaKm = distanciaKm;
    }

    @Override
    public String obtenerDetalles() {
        // TODO Auto-generated method stub
        return super.obtenerDetalles() + "- Distacia:"+distanciaKm+"km"; 

    }
}
