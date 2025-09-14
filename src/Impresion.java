import java.util.LinkedList;
import java.util.Queue;

public class Impresion {
  private Queue<String> cola;
 public Impresion() {
     cola = new LinkedList<>();
    }
    public void agregar(String doc) {
        cola.add(doc);
    }
    public String atender() {
        return cola.poll();
    }
    public void mostrarEstado() {
        System.out.println(cola);
    }
}
