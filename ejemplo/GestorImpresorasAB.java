import java.util.concurrent.Semaphore;

public class GestorImpresorasAB {
    
    private int cantImpA;
    private int cantImpB; 
    private int canTot;
    private ImpresoraAB[] impresoras;
    private Semaphore control;

    public GestorImpresorasAB(int cantA, int cantB) {
        this.cantImpA = cantA;
        this.cantImpB = cantB; 
        this.impresoras = new ImpresoraAB[cantImpA + cantImpB]; // Total de impresoras A + B
        for (int i = 0; i < cantA; i++) {
            impresoras[i] = new ImpresoraAB(i + 1, 'A');
        }
        for (int j = cantA; j < cantA + cantB; j++) {
            impresoras[j] = new ImpresoraAB(j + 1, 'B');
        }
        this.control = new Semaphore(1);
        this.canTot = cantA + cantB; // Suma total de impresoras
    }

    public boolean solicitarImpresion(char tipo) {
        return asignarImpresora(tipo);
    }

    public boolean asignarImpresora(char t) {
        boolean asignado = false;
        int i = 0;

        while (!asignado && i < canTot) {
            try {
                control.acquire();
                if (impresoras[i].estaDisponible()) {
                    asignado = impresoras[i].imprimir(t);
                }
            } catch (InterruptedException ex) {
                ex.printStackTrace();
            } finally {
                control.release(); // Asegura que el semáforo se libera 
            }
            i++;
        }
        return asignado;
    }
}
