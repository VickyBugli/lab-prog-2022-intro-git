import java.util.Random;

public class ClienteAB extends Thread {

    private String nombre;
    private GestorImpresorasAB gestor;

    public ClienteAB(String n, GestorImpresorasAB g) {
        super(n);
        this.gestor = g;
    }

    public void run() {
        Random random = new Random();
        boolean exitoso = false;
        char tipoImp = '.';

        // Generar un número aleatorio entre 1 y 3
        int numeroAleatorio = random.nextInt(3) + 1;
        switch (numeroAleatorio) {
            case 1:
                tipoImp = 'A';
                break;
            case 2:
                tipoImp = 'B';
                break;
            case 3:
                tipoImp = 'X';
                break;
        }
        while (!exitoso) { // Continua hasta que haya impreso su documento
            System.out.println(Thread.currentThread().getName() + " solicita impresión de tipo: " + tipoImp);
            exitoso = this.gestor.solicitarImpresion(tipoImp);
        }
    }

}
