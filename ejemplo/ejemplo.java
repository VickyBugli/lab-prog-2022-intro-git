

public class ejemplo {

     public static void main(String[] args) {
        GestorImpresorasAB g = new GestorImpresorasAB(1,1);
        Thread[] clientes = new Thread[100];

        for (int i = 0; i < 100; i++) {
            clientes[i] = new ClienteAB("Cliente " + (i+1), g);
            clientes[i].start();
        }
    }
    
}