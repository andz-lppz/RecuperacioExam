public class Main {
    public static void main(String[] args) {

        GestorEnvios gestor = new GestorEnvios(4);

        EnvioLocal l1 = new EnvioLocal("L001", "Juan Perez", 50.0, 10);
        EnvioLocal l2 = new EnvioLocal("L002", "Ana Gomez", 75.0, 25);

        EnvioInternacional i1 = new EnvioInternacional("I001", "Carlos Ruiz", 120.0, 30.0);
        EnvioInternacional i2 = new EnvioInternacional("I002", "Maria Lopez", 200.0, 55.0);

        gestor.agregarEnvio(l1);
        gestor.agregarEnvio(l2);
        gestor.agregarEnvio(i1);
        gestor.agregarEnvio(i2);

        double total = 0;

        for (int i = 0; i < gestor.getEnvios().length; i++) {
            System.out.println(gestor.getEnvios()[i].obtenerDetalles());

            total+= gestor.getEnvios()[i].getCostoBase(); 


           
    

        }
        System.err.println("TOTALL: "+ total);


    }

}


