
public class App {
    public static void main(String[] args) throws Exception {
        Impresion cola = new Impresion();
     
        cola.agregar("Documento1");
        cola.agregar("Documento2");
        cola.agregar("Documento3");
        System.out.println("cola despues de agregar 3 documentos:");
        
        cola.mostrarEstado();
    String atendido = cola.atender();
        System.out.println("Documento atendido: " + atendido);
        System.out.println("cola despues de atender el primero:");
        cola.mostrarEstado();

        cola.agregar("Documento4");
            System.out.println("\n cola despues de agregar otro documento:");
            cola.mostrarEstado();
        
}
}