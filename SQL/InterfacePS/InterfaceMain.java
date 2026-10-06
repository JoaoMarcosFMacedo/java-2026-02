public class InterfaceMain {
    
    
    public static void main(String[] args) {

        IExemplo ex = new Exemplo();
        
        String nome = "Marcos";

        System.out.println(ex.metodoInt());
        System.out.println(ex.metodoString(nome));
        ex.grito();

        ex = new Exemplo2();
        
        nome = "Paulo";
        System.out.println(ex.metodoInt());
        System.out.println(ex.metodoString(nome));

        
        ex.grito();
        
    }
}
