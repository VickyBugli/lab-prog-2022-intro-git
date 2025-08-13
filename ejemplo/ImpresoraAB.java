import java.util.Random;
import java.util.concurrent.Semaphore;


public class ImpresoraAB {
    
    private boolean disponible;
    private int numId;
    private char tipoImpresora;
    private Semaphore imprimiendo;

    public ImpresoraAB(int num, char tipo) {
        this.numId = num;
        this.disponible = true;
        imprimiendo = new Semaphore(1);
        this.tipoImpresora = tipo;
    }

    public boolean imprimir(char t) {
        Random r = new Random();
        boolean exito = false;

        try {
            imprimiendo.acquire();
            if (this.disponible && (this.tipoImpresora == t || t == 'X')) {
                this.disponible = false;
                exito = true;
                System.out.println("La impresora " + this.numId + " está atendiendo la impresión de: " + Thread.currentThread().getName());
                Thread.sleep(r.nextInt(3000) + 1000);
                System.out.println("La impresora " + this.numId + " (tipo:" + this.tipoImpresora + ") terminó la impresión de: " + Thread.currentThread().getName());
                this.disponible = true;
            }
        } catch (InterruptedException ex) {
            ex.printStackTrace();
        } finally {
            imprimiendo.release();
        }
        return exito;
    }

    public boolean estaDisponible() {
        return this.disponible;
    }
}